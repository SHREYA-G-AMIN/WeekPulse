package model;
import dao.WeeklyPlanDAO;

import java.time.LocalDate;
import java.util.List;

public class WeeklyPlanTest {

    public static void main(String[] args) {

        WeeklyPlanDAO dao = new WeeklyPlanDAO();

        // Example user_id (must exist)
        int userId = 1;

        WeeklyPlan plan = new WeeklyPlan(
                userId,
                LocalDate.of(2026, 1, 13),
                LocalDate.of(2026, 1, 19),
                25
        );

        boolean created = dao.createWeeklyPlan(plan);
        System.out.println("Weekly plan created: " + created);

        List<WeeklyPlan> plans = dao.getPlansByUser(userId);
        System.out.println("Plans for user " + userId + ":");

        for (WeeklyPlan p : plans) {
            System.out.println(
                p.getWeekStart() + " → " + p.getWeekEnd() +
                " | Hours: " + p.getTotalHours()
            );
        }
    }
}

