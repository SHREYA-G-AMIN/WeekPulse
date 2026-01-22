package controller;

import io.javalin.Javalin;
import service.StreakService;

public class StreakController {

    public static void register(Javalin app) {

        StreakService service = new StreakService();

        app.post("/streak/{userId}", ctx -> {
            int userId = Integer.parseInt(ctx.pathParam("userId"));
            service.updateStreak(userId);
            ctx.result("Streak updated");
        });
    }
}

