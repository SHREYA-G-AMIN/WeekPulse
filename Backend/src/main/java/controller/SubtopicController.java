package controller;

import dao.SubtopicDAO;
import io.javalin.Javalin;
import model.Subtopic;

public class SubtopicController {

    SubtopicDAO dao = new SubtopicDAO();

    public SubtopicController(Javalin app) {

        app.post("/subtopic", ctx -> {
            Subtopic s = ctx.bodyAsClass(Subtopic.class);
            dao.addSubtopic(s);
            ctx.status(201);
        });

        app.get("/subtopic/{subjectId}", ctx -> {
            int subjectId = Integer.parseInt(ctx.pathParam("subjectId"));
            ctx.json(dao.getSubtopicsBySubjectId(subjectId));
        });

        // ✅ correct update
        app.put("/subtopic/{id}", ctx -> {
            int id = Integer.parseInt(ctx.pathParam("id"));
            boolean completed = Boolean.parseBoolean(ctx.queryParam("completed"));

            boolean success = dao.updateSubtopicCompleted(id, completed);
            ctx.json(success);
        });

        app.delete("/subtopic/{id}", ctx -> {
            int id = Integer.parseInt(ctx.pathParam("id"));
            ctx.json(dao.deleteSubtopic(id));
        });
    }
}
