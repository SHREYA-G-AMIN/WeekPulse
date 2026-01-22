import io.javalin.Javalin;
import controller.*;

public class App {

    public static void main(String[] args) {

        Javalin app = Javalin.create().start(7070);

        app.get("/", ctx -> ctx.result("WeekPulse backend is alive 🚀"));

        WeeklyPlanController.register(app);
        TaskController.register(app);
        StreakController.register(app);
    }
}
