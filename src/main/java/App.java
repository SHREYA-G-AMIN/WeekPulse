import io.javalin.Javalin;

public class App {

    public static void main(String[] args) {

        Javalin app = Javalin.create().start(7070);

        app.get("/", ctx -> ctx.result("WeekPulse backend is alive 🚀"));
    }
}
