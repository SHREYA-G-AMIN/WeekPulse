package service;
import dao.StreakDAO;
import model.Streak;
import java.time.LocalDate;

public class StreakService {

    private StreakDAO streakDAO = new StreakDAO();

    public void updateStreak(int userId) throws Exception {

        streakDAO.createIfNotExists(userId);
        Streak streak = streakDAO.getByUserId(userId);

        LocalDate today = LocalDate.now();
        LocalDate lastCompleted =
                streak.getLastCompletedDate() == null
                ? null
                : LocalDate.parse(streak.getLastCompletedDate());

        if (lastCompleted == null || lastCompleted.isBefore(today.minusDays(1))) {
            streak.setCurrentStreak(1);
        }
        else if (lastCompleted.equals(today.minusDays(1))) {
            streak.setCurrentStreak(streak.getCurrentStreak() + 1);
        }

        streak.setLastCompletedDate(today.toString());

        if (streak.getCurrentStreak() > streak.getLongestStreak()) {
            streak.setLongestStreak(streak.getCurrentStreak());
        }

        streakDAO.update(streak);
    }
}

