package model;

public class Subtopic {

    private int subtopicId;
    private int subjectId;
    private String name;
    private int estimatedHours;
    private boolean completed;
    private String dueDate;

    public Subtopic() {} // for Jackson

    public Subtopic(int subjectId, String name, int estimatedHours, boolean completed) {
        this.subjectId = subjectId;
        this.name = name;
        this.estimatedHours = estimatedHours;
        this.completed = completed;
    }

    public Subtopic(int subtopicId, int subjectId, String name, int estimatedHours, boolean completed) {
        this.subtopicId = subtopicId;
        this.subjectId = subjectId;
        this.name = name;
        this.estimatedHours = estimatedHours;
        this.completed = completed;
    }
    public Subtopic(int subtopicId, int subjectId, String name, int estimatedHours, boolean completed, String dueDate) {
        this(subtopicId, subjectId, name, estimatedHours, completed);
        this.dueDate = dueDate;
    }

    public int getSubtopicId() { return subtopicId; }
    public void setSubtopicId(int subtopicId) { this.subtopicId = subtopicId; }

    public int getSubjectId() { return subjectId; }
    public void setSubjectId(int subjectId) { this.subjectId = subjectId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getEstimatedHours() { return estimatedHours; }
    public void setEstimatedHours(int estimatedHours) { this.estimatedHours = estimatedHours; }

    public boolean isCompleted() { return completed; }
    public void setCompleted(boolean completed) { this.completed = completed; }
    public String getDueDate() { return dueDate; }
    public void setDueDate(String dueDate) { this.dueDate = dueDate; }
}
