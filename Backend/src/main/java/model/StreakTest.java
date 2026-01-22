package model;
import service.StreakService;
public class StreakTest {
    public static void main(String[] args) throws Exception {
        StreakService service = new StreakService();

        service.updateStreak(1); // simulate user completed a task

        System.out.println("Streak updated successfully!");
    }
}
