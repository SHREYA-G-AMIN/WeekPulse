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

        app.put("/subtopic/complete/{id}", ctx -> {
            int id = Integer.parseInt(ctx.pathParam("id"));
            boolean completed = Boolean.parseBoolean(ctx.queryParam("completed"));
            dao.updateCompleted(id, completed);
            ctx.status(200);
        });
    }
}

