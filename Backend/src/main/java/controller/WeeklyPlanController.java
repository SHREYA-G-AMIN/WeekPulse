package controller;

import dao.WeeklyPlanDAO;
import model.WeeklyPlan;
import io.javalin.Javalin;

import java.time.LocalDate;
import java.util.List;

public class WeeklyPlanController {

    public static void register(Javalin app) {

        WeeklyPlanDAO dao = new WeeklyPlanDAO();

        // Create weekly plan
        app.post("/weekly-plan", ctx -> {
            int userId = Integer.parseInt(ctx.formParam("userId"));
            LocalDate start = LocalDate.parse(ctx.formParam("weekStart"));
            LocalDate end = LocalDate.parse(ctx.formParam("weekEnd"));
            int hours = Integer.parseInt(ctx.formParam("totalHours"));

            WeeklyPlan plan = new WeeklyPlan(userId, start, end, hours);
            boolean created = dao.createWeeklyPlan(plan);

            ctx.result(created ? "Weekly plan created" : "Failed");
        });

        // Fetch plans
        app.get("/weekly-plan/{userId}", ctx -> {
            int userId = Integer.parseInt(ctx.pathParam("userId"));
            List<WeeklyPlan> plans = dao.getPlansByUser(userId);
            ctx.json(plans);
        });
    }
}
