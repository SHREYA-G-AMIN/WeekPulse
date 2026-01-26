package model;

public class Subtopic {

    private int subtopicId;
    private int subjectId;
    private String name;
    private int estimatedHours;
    private boolean completed;   // ✅ missing field

    // constructor for INSERT (no subtopicId yet)
    public Subtopic(int subjectId, String name, int estimatedHours, boolean completed) {
        this.subjectId = subjectId;
        this.name = name;
        this.estimatedHours = estimatedHours;
        this.completed = completed;
    }

    // constructor for FETCH from DB
    public Subtopic(int subtopicId, int subjectId, String name, int estimatedHours, boolean completed) {
        this.subtopicId = subtopicId;
        this.subjectId = subjectId;
        this.name = name;
        this.estimatedHours = estimatedHours;
        this.completed = completed;
    }

    public int getSubtopicId() {
        return subtopicId;
    }

    public int getSubjectId() {
        return subjectId;
    }

    public String getName() {
        return name;
    }

    public int getEstimatedHours() {
        return estimatedHours;
    }

    public boolean isCompleted() {   // ✅ needed by DAO
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }
}
