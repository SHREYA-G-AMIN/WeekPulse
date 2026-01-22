package model;
public class Subject {

    private int subjectId;
    private int planId;
    private String name;
    private int totalHours;

    // Constructor (insert)
    public Subject(int planId, String name, int totalHours) {
        this.planId = planId;
        this.name = name;
        this.totalHours = totalHours;
    }

    // Constructor (fetch)
    public Subject(int subjectId, int planId, String name, int totalHours) {
        this.subjectId = subjectId;
        this.planId = planId;
        this.name = name;
        this.totalHours = totalHours;
    }

    public int getSubjectId() { return subjectId; }
    public int getPlanId() { return planId; }
    public String getName() { return name; }
    public int getTotalHours() { return totalHours; }
}
