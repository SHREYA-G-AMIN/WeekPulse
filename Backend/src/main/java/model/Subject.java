package model;

public class Subject {

    private int subjectId;
    private int planId;
    private String name;
    private int totalHours;
    private int totalTasks;
private int completedTasks;
private int completedHours;

    // Empty constructor (VERY IMPORTANT for Jackson)
    public Subject() {}

    // Constructor for insert
    public Subject(int planId, String name, int totalHours) {
        this.planId = planId;
        this.name = name;
        this.totalHours = totalHours;
    }

    // Constructor for fetch
    public Subject(int subjectId, int planId, String name, int totalHours, int completedHours) {
        this.subjectId = subjectId;
        this.planId = planId;
        this.name = name;
        this.totalHours = totalHours;
        this.completedHours = completedHours;
    }

    // Getters & setters
    public int getSubjectId() { return subjectId; }
    public void setSubjectId(int subjectId) { this.subjectId = subjectId; }

    public int getPlanId() { return planId; }
    public void setPlanId(int planId) { this.planId = planId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getTotalHours() { return totalHours; }
    public void setTotalHours(int totalHours) { this.totalHours = totalHours; }
    public int getTotalTasks() { return totalTasks; }
public void setTotalTasks(int totalTasks) { this.totalTasks = totalTasks; }

public int getCompletedTasks() { return completedTasks; }
public void setCompletedTasks(int completedTasks) { this.completedTasks = completedTasks; }
public int getCompletedHours() {
    return completedHours;
}
}

