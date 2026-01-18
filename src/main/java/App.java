
import java.util.*;
import io.javalin.Javalin;

public class App {

    public static void main(String[] args) {

        Javalin app = Javalin.create(config -> {
            config.http.defaultContentType = "application/json";
        }).start(7000);

        app.get("/", ctx -> {
            ctx.result("WeekPulse API running 🚀");
        });
    }
}
