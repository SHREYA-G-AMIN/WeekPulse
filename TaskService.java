public class TaskService {

    private TaskDAO taskDAO = new TaskDAO();
    private StreakService streakService = new StreakService();

    public boolean completeTask(int taskId, int userId) throws Exception {

        boolean updated = taskDAO.markTaskCompleted(taskId);

        if (updated) {
            streakService.updateStreak(userId);
        }

        return updated;
    }
}
