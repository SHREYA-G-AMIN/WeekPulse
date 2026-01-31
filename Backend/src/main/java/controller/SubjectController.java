package controller;

import dao.SubjectDAO;
import io.javalin.Javalin;
import model.Subject;

public class SubjectController {

    SubjectDAO dao = new SubjectDAO();

    public SubjectController(Javalin app) {

        // ✅ Add Subject
        app.post("/subjects", ctx -> {
            Subject subject = ctx.bodyAsClass(Subject.class);
            boolean success = dao.addSubject(subject);
            ctx.json(success);
        });

        // ✅ Get subjects by planId
        app.get("/subjects/{planId}", ctx -> {
            int planId = Integer.parseInt(ctx.pathParam("planId"));
            ctx.json(dao.getSubjectsByPlanId(planId));
        });

        // ✅ Get subjects with progress (completed hours)
        app.get("/subjects/progress/{planId}", ctx -> {
            int planId = Integer.parseInt(ctx.pathParam("planId"));
            ctx.json(dao.getSubjectsWithProgress(planId));
        });

        // ✅ Delete subject (optional but useful)
        app.delete("/subjects/{id}", ctx -> {
            int id = Integer.parseInt(ctx.pathParam("id"));
            boolean success = dao.deleteSubject(id);
            ctx.json(success);
        });
        // Updating hours 
        app.put("/subjects/{id}", ctx -> {
    int id = Integer.parseInt(ctx.pathParam("id"));
    Subject s = ctx.bodyAsClass(Subject.class);
    boolean success = dao.updateSubjectHours(id, s.getTotalHours());
    ctx.json(success);
});

    }
}


