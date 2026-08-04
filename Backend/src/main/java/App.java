import dao.*;
import io.javalin.Javalin;
import io.javalin.http.HttpStatus;
import io.javalin.http.UnauthorizedResponse;
import model.*;
import org.mindrot.jbcrypt.BCrypt;
import service.StreakService;
import service.ResetLinkService;
import service.DemoDataService;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Base64;
import java.util.LinkedHashMap;
import java.util.Map;

public class App {
    public static void main(String[] args) {
        int port = Integer.parseInt(System.getenv().getOrDefault("PORT", "7070"));
        String allowedOrigin = System.getenv().getOrDefault("FRONTEND_URL", "http://localhost:3000");

        UserDAO users = new UserDAO();
        WeeklyPlanDAO plans = new WeeklyPlanDAO();
        SubjectDAO subjects = new SubjectDAO();
        SubtopicDAO subtopics = new SubtopicDAO();
        StreakDAO streaks = new StreakDAO();
        SessionDAO sessions = new SessionDAO();
        OwnershipDAO ownership = new OwnershipDAO();
        ReviewDAO reviews = new ReviewDAO();
        PasswordResetDAO passwordResets = new PasswordResetDAO();
        ResetLinkService resetLinks = new ResetLinkService();
        new DemoDataService().seedIfConfigured();

        Javalin app = Javalin.create(config -> config.plugins.enableCors(cors ->
                cors.add(rule -> rule.allowHost(allowedOrigin))
        )).start(port);

        app.exception(Exception.class, (error, ctx) -> {
            error.printStackTrace();
            if (ctx.status().getCode() < 400) ctx.status(HttpStatus.INTERNAL_SERVER_ERROR);
            ctx.json(Map.of("message", "Something went wrong. Please try again."));
        });

        app.before(ctx -> {
            String path = ctx.path();
            if (ctx.method().name().equals("OPTIONS") || path.equals("/") || path.equals("/health") ||
                    path.equals("/user/login") || path.equals("/user/signup") || path.equals("/user/forgot-password") || path.equals("/user/reset-password")) return;
            String header = ctx.header("Authorization");
            if (header == null || !header.startsWith("Bearer ")) {
                throw new UnauthorizedResponse("Please sign in to continue.");
            }
            Integer userId = sessions.findUserId(header.substring(7));
            if (userId == null) {
                throw new UnauthorizedResponse("Your session has expired.");
            }
            ctx.attribute("userId", userId);
            ctx.attribute("sessionToken", header.substring(7));
        });

        app.get("/", ctx -> ctx.json(Map.of("name", "WeekPulse API", "status", "healthy")));
        app.get("/health", ctx -> ctx.json(Map.of("status", "ok")));

        app.post("/user/signup", ctx -> {
            Map<String, String> body = ctx.bodyAsClass(Map.class);
            String name = clean(body.get("name"));
            String email = clean(body.get("email")).toLowerCase();
            String password = body.getOrDefault("password", "");
            if (name.length() < 2 || !email.contains("@") || password.length() < 8) {
                ctx.status(HttpStatus.BAD_REQUEST).json(Map.of("message", "Enter a valid name, email and an 8-character password."));
                return;
            }
            if (users.emailExists(email)) {
                ctx.status(HttpStatus.CONFLICT).json(Map.of("message", "An account with this email already exists."));
                return;
            }
            User user = new User(0, name, email, BCrypt.hashpw(password, BCrypt.gensalt(12)));
            if (!users.createUser(user)) {
                ctx.status(HttpStatus.INTERNAL_SERVER_ERROR).json(Map.of("message", "Could not create your account."));
                return;
            }
            ctx.status(HttpStatus.CREATED).json(Map.of("message", "Account created successfully."));
        });

        app.post("/user/login", ctx -> {
            Map<String, String> body = ctx.bodyAsClass(Map.class);
            User user = users.getUserByEmail(clean(body.get("email")).toLowerCase());
            String password = body.getOrDefault("password", "");
            if (user == null || !BCrypt.checkpw(password, user.getPasswordHash())) {
                ctx.status(HttpStatus.UNAUTHORIZED).json(Map.of("message", "Incorrect email or password."));
                return;
            }
            Map<String, Object> profile = new LinkedHashMap<>();
            profile.put("userId", user.getUserId());
            profile.put("name", user.getName());
            profile.put("email", user.getEmail());
            Map<String, Object> response = new LinkedHashMap<>();
            response.put("user", profile);
            response.put("token", sessions.create(user.getUserId()));
            ctx.json(response);
        });
        app.post("/user/logout", ctx -> {
            sessions.delete(ctx.attribute("sessionToken"));
            ctx.status(HttpStatus.NO_CONTENT);
        });
        app.post("/user/forgot-password",ctx->{
            Map<String,String> body=ctx.bodyAsClass(Map.class);String address=clean(body.get("email")).toLowerCase();User user=users.getUserByEmail(address);
            if(user!=null){String token=newResetToken();passwordResets.create(user.getUserId(),hashToken(token),Instant.now().plus(30,ChronoUnit.MINUTES));String frontend=System.getenv().getOrDefault("FRONTEND_URL","http://localhost:3000");resetLinks.deliver(address,frontend+"/reset-password?token="+token);}
            ctx.json(Map.of("message","If that email is registered, a reset link is on its way."));
        });
        app.post("/user/reset-password",ctx->{
            Map<String,String> body=ctx.bodyAsClass(Map.class);String token=body.getOrDefault("token","");String password=body.getOrDefault("password","");
            if(token.isBlank()||password.length()<8){ctx.status(HttpStatus.BAD_REQUEST).json(Map.of("message","Use a valid reset link and an 8-character password."));return;}
            Integer userId=passwordResets.consume(hashToken(token));if(userId==null){ctx.status(HttpStatus.BAD_REQUEST).json(Map.of("message","This reset link is invalid or has expired."));return;}
            users.updatePassword(userId,BCrypt.hashpw(password,BCrypt.gensalt(12)));sessions.deleteForUser(userId);ctx.json(Map.of("message","Password updated. You can now sign in."));
        });

        app.post("/weekly-plan", ctx -> {
            WeeklyPlan plan = ctx.bodyAsClass(WeeklyPlan.class);
            plan.setUserId(authUser(ctx));
            if (plan.getWeekStart() == null || plan.getWeekEnd() == null ||
                    plan.getWeekEnd().isBefore(plan.getWeekStart()) || plan.getTotalHours() <= 0) {
                ctx.status(HttpStatus.BAD_REQUEST).json(Map.of("message", "Enter a valid week and study-hour goal."));
                return;
            }
            plans.createWeeklyPlan(plan);
            ctx.status(HttpStatus.CREATED).json(Map.of("message", "Plan created."));
        });
        app.get("/weekly-plan/{userId}", ctx -> ctx.json(plans.getPlansByUser(authUser(ctx))));
        app.delete("/weekly-plan/{planId}", ctx -> {
            int userId = authUser(ctx);
            boolean deleted = plans.deletePlan(ctx.pathParamAsClass("planId", Integer.class).get(), userId);
            ctx.status(deleted ? HttpStatus.NO_CONTENT : HttpStatus.NOT_FOUND);
        });
        app.put("/weekly-plan/{planId}",ctx->{int id=ctx.pathParamAsClass("planId",Integer.class).get();WeeklyPlan plan=ctx.bodyAsClass(WeeklyPlan.class);if(plan.getWeekStart()==null||plan.getWeekEnd()==null||plan.getWeekEnd().isBefore(plan.getWeekStart())||plan.getTotalHours()<=0){ctx.status(HttpStatus.BAD_REQUEST).json(Map.of("message","Enter a valid week and study-hour goal."));return;}ctx.json(Map.of("updated",plans.updatePlan(id,authUser(ctx),plan.getWeekStart(),plan.getWeekEnd(),plan.getTotalHours())));});

        app.post("/subjects", ctx -> {
            Subject subject = ctx.bodyAsClass(Subject.class);
            if (!ownership.plan(subject.getPlanId(), authUser(ctx))) { ctx.status(HttpStatus.NOT_FOUND); return; }
            if (clean(subject.getName()).isEmpty() || subject.getTotalHours() <= 0) {
                ctx.status(HttpStatus.BAD_REQUEST).json(Map.of("message", "Subject name and hours are required."));
                return;
            }
            subject.setName(clean(subject.getName()));
            subjects.addSubject(subject);
            ctx.status(HttpStatus.CREATED).json(subject);
        });
        app.get("/subjects/{planId}", ctx -> {
            int id = ctx.pathParamAsClass("planId", Integer.class).get();
            if (!ownership.plan(id, authUser(ctx))) { ctx.status(HttpStatus.NOT_FOUND); return; }
            ctx.json(subjects.getSubjectsWithProgress(id));
        });
        app.put("/subjects/{id}", ctx -> {
            int id = ctx.pathParamAsClass("id", Integer.class).get();
            if (!ownership.subject(id, authUser(ctx))) { ctx.status(HttpStatus.NOT_FOUND); return; }
            Subject subject = ctx.bodyAsClass(Subject.class);
            if (clean(subject.getName()).isEmpty() || subject.getTotalHours() <= 0) { ctx.status(HttpStatus.BAD_REQUEST); return; }
            ctx.json(Map.of("updated", subjects.updateSubject(id,clean(subject.getName()),subject.getTotalHours())));
        });
        app.delete("/subjects/{id}", ctx -> {
            int id = ctx.pathParamAsClass("id", Integer.class).get();
            if (!ownership.subject(id, authUser(ctx))) { ctx.status(HttpStatus.NOT_FOUND); return; }
            boolean deleted = subjects.deleteSubject(id);
            ctx.status(deleted ? HttpStatus.NO_CONTENT : HttpStatus.NOT_FOUND);
        });

        app.post("/subtopics", ctx -> {
            Subtopic task = ctx.bodyAsClass(Subtopic.class);
            if (!ownership.subject(task.getSubjectId(), authUser(ctx))) { ctx.status(HttpStatus.NOT_FOUND); return; }
            if (clean(task.getName()).isEmpty() || task.getEstimatedHours() <= 0) {
                ctx.status(HttpStatus.BAD_REQUEST).json(Map.of("message", "Task name and estimated hours are required."));
                return;
            }
            task.setName(clean(task.getName()));
            subtopics.addSubtopic(task);
            ctx.status(HttpStatus.CREATED).json(task);
        });
        app.get("/subtopics/{subjectId}", ctx -> {
            int id = ctx.pathParamAsClass("subjectId", Integer.class).get();
            if (!ownership.subject(id, authUser(ctx))) { ctx.status(HttpStatus.NOT_FOUND); return; }
            ctx.json(subtopics.getSubtopicsBySubjectId(id));
        });
        app.put("/subtopics/{id}", ctx -> {
            int id = ctx.pathParamAsClass("id", Integer.class).get();
            if (!ownership.subtopic(id, authUser(ctx))) { ctx.status(HttpStatus.NOT_FOUND); return; }
            Map<String, Object> body = ctx.bodyAsClass(Map.class);
            if(body.containsKey("completed")){
                boolean completed=Boolean.TRUE.equals(body.get("completed"));boolean updated=subtopics.updateSubtopicCompleted(id,completed);if(updated&&completed)new StreakService().updateStreak(authUser(ctx));ctx.json(Map.of("updated",updated));
            }else{
                String name=clean((String)body.get("name"));int hours=((Number)body.getOrDefault("estimatedHours",0)).intValue();String dueDate=(String)body.get("dueDate");if(name.isEmpty()||hours<=0){ctx.status(HttpStatus.BAD_REQUEST).json(Map.of("message","Task name and hours are required."));return;}ctx.json(Map.of("updated",subtopics.updateSubtopic(id,name,hours,dueDate)));
            }
        });
        app.delete("/subtopics/{id}", ctx -> {
            int id = ctx.pathParamAsClass("id", Integer.class).get();
            if (!ownership.subtopic(id, authUser(ctx))) { ctx.status(HttpStatus.NOT_FOUND); return; }
            boolean deleted = subtopics.deleteSubtopic(id);
            ctx.status(deleted ? HttpStatus.NO_CONTENT : HttpStatus.NOT_FOUND);
        });

        app.get("/streak/{userId}", ctx -> {
            int userId = authUser(ctx);
            streaks.createIfNotExists(userId);
            ctx.json(streaks.getByUserId(userId));
        });
        app.get("/today", ctx -> {
            String date = ctx.queryParam("date");
            if (date == null || date.isBlank()) date = java.time.LocalDate.now().toString();
            ctx.json(subtopics.getTodayForUser(authUser(ctx), date));
        });
        app.get("/weekly-review/{planId}",ctx->{int id=ctx.pathParamAsClass("planId",Integer.class).get();if(!ownership.plan(id,authUser(ctx))){ctx.status(HttpStatus.NOT_FOUND);return;}ctx.json(reviews.get(id));});
        app.put("/weekly-review/{planId}",ctx->{int id=ctx.pathParamAsClass("planId",Integer.class).get();if(!ownership.plan(id,authUser(ctx))){ctx.status(HttpStatus.NOT_FOUND);return;}Map<String,String> body=ctx.bodyAsClass(Map.class);String reflection=clean(body.get("reflection"));if(reflection.length()>2000){ctx.status(HttpStatus.BAD_REQUEST).json(Map.of("message","Reflection must be under 2,000 characters."));return;}reviews.saveReflection(id,reflection);ctx.json(reviews.get(id));});
    }

    private static String clean(String value) {
        return value == null ? "" : value.trim();
    }
    private static int authUser(io.javalin.http.Context ctx) {
        return ctx.attribute("userId");
    }
    private static String newResetToken(){byte[] bytes=new byte[32];new SecureRandom().nextBytes(bytes);return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);}
    private static String hashToken(String token){try{byte[] bytes=MessageDigest.getInstance("SHA-256").digest(token.getBytes(StandardCharsets.UTF_8));return Base64.getEncoder().encodeToString(bytes);}catch(Exception e){throw new RuntimeException(e);}}
}
