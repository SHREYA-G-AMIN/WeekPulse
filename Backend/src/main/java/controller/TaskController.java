package controller;

import io.javalin.Javalin;
import service.TaskService;

public class TaskController {

    public static void register(Javalin app) {

        TaskService service = new TaskService();

        app.put("/task/complete/{taskId}", ctx -> {
            int taskId = Integer.parseInt(ctx.pathParam("taskId"));
            int userId = Integer.parseInt(ctx.queryParam("userId"));

            boolean success = service.completeTask(taskId, userId);
            ctx.result(success ? "Task completed" : "Already completed");
        });
    }
}

