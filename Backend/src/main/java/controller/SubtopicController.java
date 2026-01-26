package controller;

import dao.SubtopicDAO;
import io.javalin.Javalin;
import model.Subtopic;

public class SubtopicController {

    private SubtopicDAO subtopicDAO = new SubtopicDAO();

    public SubtopicController(Javalin app) {

        app.get("/subtopic/{subjectId}", ctx -> {
            int subjectId = Integer.parseInt(ctx.pathParam("subjectId"));
            ctx.json(subtopicDAO.getSubtopicsBySubjectId(subjectId));
        });

        app.post("/subtopic/{subjectId}", ctx -> {
            int subjectId = Integer.parseInt(ctx.pathParam("subjectId"));
            Subtopic subtopic = ctx.bodyAsClass(Subtopic.class);
            ctx.json(subtopicDAO.addSubtopic(subjectId, subtopic));
        });

        app.put("/subtopic/complete/{id}", ctx -> {
            int id = Integer.parseInt(ctx.pathParam("id"));
            boolean completed = Boolean.parseBoolean(ctx.queryParam("completed"));
            ctx.json(subtopicDAO.updateSubtopicStatus(id, completed));
        });
    }
}

