package model;
import service.TaskService;
public class TaskTest {

    public static void main(String[] args) {

        TaskService taskService = new TaskService();

        try {
            boolean success = taskService.completeTask(1, 1);
            System.out.println(success ? "Task completed!" : "Already completed / Invalid task");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
