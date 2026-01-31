import controller.SubtopicController;
import dao.SubjectDAO;
import dao.SubtopicDAO;
import dao.TaskDAO;
import dao.UserDAO;
import dao.WeeklyPlanDAO;
import io.javalin.Javalin;
import model.Subject;
import model.User;
import model.WeeklyPlan;   // ✅ REQUIRED
public class App {

    public static void main(String[] args) {

        Javalin app = Javalin.create(config -> {
            config.plugins.enableCors(cors -> cors.add(it -> it.anyHost()));
        }).start(7070);

        new SubtopicController(app);

        UserDAO userDAO = new UserDAO();
        WeeklyPlanDAO weeklyPlanDAO = new WeeklyPlanDAO();
        SubjectDAO subjectDAO = new SubjectDAO();
        TaskDAO taskDAO = new TaskDAO();
        SubtopicDAO subtopicDAO = new SubtopicDAO();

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
            weeklyPlanDAO.createWeeklyPlan(plan);
            ctx.status(201);
        });

        // Get weekly plans
        app.get("/weekly-plan/{userId}", ctx -> {
            int userId = Integer.parseInt(ctx.pathParam("userId"));
            ctx.json(weeklyPlanDAO.getPlansByUser(userId));
        });

        // Add subject
        app.post("/subject", ctx -> {
            Subject subject = ctx.bodyAsClass(Subject.class);
            ctx.json(subjectDAO.addSubject(subject));
        });
// subject progress status
        app.get("/subjects/progress/{planId}", ctx -> {
    int planId = Integer.parseInt(ctx.pathParam("planId"));
    SubjectDAO dao = new SubjectDAO();
    ctx.json(dao.getSubjectsWithProgress(planId));
});
// deleting subjects
app.delete("/subjects/{id}", ctx -> {
    int id = Integer.parseInt(ctx.pathParam("id"));
    SubjectDAO dao = new SubjectDAO();
    boolean success = dao.deleteSubject(id);
    ctx.json(success);
});

//update subject hours
app.put("/subjects/{id}", ctx -> {
    System.out.println("UPDATE SUBJECT HIT");
    int id = Integer.parseInt(ctx.pathParam("id"));
    int totalHours = Integer.parseInt(ctx.queryParam("totalHours"));
    subjectDAO.updateSubjectHours(id, totalHours);

    ctx.result("Updated");
});

app.put("/subtopic/{id}", ctx -> {
    int taskId = Integer.parseInt(ctx.pathParam("id"));
    boolean completed = Boolean.parseBoolean(ctx.queryParam("completed"));

    boolean result = subtopicDAO.updateSubtopicCompleted(taskId, completed);

    ctx.json(result);
});




    }
}

