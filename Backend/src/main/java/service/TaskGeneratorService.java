package service;
import dao.TaskDAO;
import model.Task;
import java.time.LocalDate;
import java.util.*;

public class TaskGeneratorService {

    private TaskDAO taskDAO = new TaskDAO();

    public void generateTasks(
            int userId,
            LocalDate weekStart,
            int studyDays,
            Map<Integer, Integer> subtopicHours
    ) {

        List<Integer> subtopicQueue = new ArrayList<>();

        for (Map.Entry<Integer, Integer> entry : subtopicHours.entrySet()) {
            for (int i = 0; i < entry.getValue(); i++) {
                subtopicQueue.add(entry.getKey());
            }
        }

        int index = 0;

        for (int day = 0; day < studyDays; day++) {
            LocalDate date = weekStart.plusDays(day);

            int dailyLimit = Math.max(1, subtopicQueue.size() / studyDays);

            for (int h = 0; h < dailyLimit && index < subtopicQueue.size(); h++) {
                Task task = new Task(
                        subtopicQueue.get(index),
                        userId,
                        date,
                        1
                );
                taskDAO.addTask(task);
                index++;
            }
        }
    }
}
