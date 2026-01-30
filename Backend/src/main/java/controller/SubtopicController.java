package controller;

import dao.SubtopicDAO;
import io.javalin.Javalin;
import model.Subtopic;

public class SubtopicController {

    SubtopicDAO dao = new SubtopicDAO();

    public SubtopicController(Javalin app) {

        // Add subtopic
        app.post("/subtopic", ctx -> {
            Subtopic s = ctx.bodyAsClass(Subtopic.class);
            dao.addSubtopic(s);
            ctx.status(201);
        });

        // Get subtopics by subjectId
        app.get("/subtopic/{subjectId}", ctx -> {
            int subjectId = Integer.parseInt(ctx.pathParam("subjectId"));
            ctx.json(dao.getSubtopicsBySubjectId(subjectId));
        });

        // Update completed
        app.put("/subtopic/complete/{id}", ctx -> {
            int id = Integer.parseInt(ctx.pathParam("id"));
            boolean completed = Boolean.parseBoolean(ctx.queryParam("completed"));
            dao.updateCompleted(id, completed);
            ctx.status(200);
        });

        // ✅ Delete subtopic
        app.delete("/subtopic/{id}", ctx -> {
            int id = Integer.parseInt(ctx.pathParam("id"));
            boolean success = dao.deleteSubtopic(id);
            ctx.json(success);
        });
    }
}


