package model;
public class Subtopic {

    private int subtopicId;
    private int subjectId;
    private String name;
    private int estimatedHours;

    public Subtopic(int subjectId, String name, int estimatedHours) {
        this.subjectId = subjectId;
        this.name = name;
        this.estimatedHours = estimatedHours;
    }

    public Subtopic(int subtopicId, int subjectId, String name, int estimatedHours) {
        this.subtopicId = subtopicId;
        this.subjectId = subjectId;
        this.name = name;
        this.estimatedHours = estimatedHours;
    }

    public int getSubtopicId() { return subtopicId; }
    public int getSubjectId() { return subjectId; }
    public String getName() { return name; }
    public int getEstimatedHours() { return estimatedHours; }
}
