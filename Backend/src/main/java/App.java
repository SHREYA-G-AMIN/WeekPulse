import controller.SubtopicController;
import dao.SubjectDAO;
import dao.UserDAO;
import dao.WeeklyPlanDAO;
import io.javalin.Javalin;
import model.Subject;
import model.User;
import model.WeeklyPlan;

public class App {

    public static void main(String[] args) {

        Javalin app = Javalin.create(config -> {
            config.plugins.enableCors(cors -> {
                cors.add(it -> it.anyHost());
            });
        }).start(7070);
        new SubtopicController(app);

        UserDAO userDAO = new UserDAO();
        WeeklyPlanDAO weeklyPlanDAO = new WeeklyPlanDAO();
SubjectDAO subjectDAO = new SubjectDAO();


        app.get("/", ctx -> ctx.result("WeekPulse backend is alive 🚀"));

        // Signup
        app.post("/user/signup", ctx -> {
            User user = ctx.bodyAsClass(User.class);
            boolean created = userDAO.createUser(user);
            ctx.json(created);
        });

        // Login
        app.post("/user/login", ctx -> {
            User req = ctx.bodyAsClass(User.class);
            User user = userDAO.getUserByEmail(req.getEmail());

            if (user != null && user.getPasswordHash().equals(req.getPasswordHash())) {
                ctx.json(user);
            } else {
                ctx.status(401).result("Invalid credentials");
            }
        });

        // Create weekly plan
        app.post("/weekly-plan", ctx -> {
            WeeklyPlan plan = ctx.bodyAsClass(WeeklyPlan.class);
            boolean created = weeklyPlanDAO.createWeeklyPlan(plan);
            ctx.json(created);
        });

        // Get weekly plans
        app.get("/weekly-plan/{userId}", ctx -> {
            int userId = Integer.parseInt(ctx.pathParam("userId"));
            ctx.json(weeklyPlanDAO.getPlansByUser(userId));
        });
        // Add subject
app.post("/subject", ctx -> {
    Subject subject = ctx.bodyAsClass(Subject.class);
    boolean created = subjectDAO.addSubject(subject);
    ctx.json(created);
});
app.get("/subject/{planId}", ctx -> {
    int planId = Integer.parseInt(ctx.pathParam("planId"));
    ctx.json(subjectDAO.getSubjectsWithProgress(planId));
});



// Get subjects by plan
app.get("/subject/{planId}", ctx -> {
    int planId = Integer.parseInt(ctx.pathParam("planId"));
    ctx.json(subjectDAO.getSubjectsByPlanId(planId));
});

    }
}
