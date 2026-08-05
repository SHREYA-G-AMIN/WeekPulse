package model;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;

public class WeeklyPlan {

    private int planId;
    private int userId;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate weekStart;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate weekEnd;

    private int totalHours;
    private int completedHours;
    private int totalTasks;
    private int completedTasks;

    public WeeklyPlan() {} // ✅ very important for Jackson

    public WeeklyPlan(int userId, LocalDate weekStart, LocalDate weekEnd, int totalHours) {
        this.userId = userId;
        this.weekStart = weekStart;
        this.weekEnd = weekEnd;
        this.totalHours = totalHours;
    }

    public WeeklyPlan(int planId, int userId, LocalDate weekStart, LocalDate weekEnd, int totalHours) {
        this.planId = planId;
        this.userId = userId;
        this.weekStart = weekStart;
        this.weekEnd = weekEnd;
        this.totalHours = totalHours;
    }

    // getters & setters (important!)
    public int getPlanId() { return planId; }
    public void setPlanId(int planId) { this.planId = planId; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public LocalDate getWeekStart() { return weekStart; }
    public void setWeekStart(LocalDate weekStart) { this.weekStart = weekStart; }

    public LocalDate getWeekEnd() { return weekEnd; }
    public void setWeekEnd(LocalDate weekEnd) { this.weekEnd = weekEnd; }

    public int getTotalHours() { return totalHours; }
    public void setTotalHours(int totalHours) { this.totalHours = totalHours; }

    public int getCompletedHours() { return completedHours; }
    public void setCompletedHours(int completedHours) { this.completedHours = completedHours; }

    public int getTotalTasks() { return totalTasks; }
    public void setTotalTasks(int totalTasks) { this.totalTasks = totalTasks; }

    public int getCompletedTasks() { return completedTasks; }
    public void setCompletedTasks(int completedTasks) { this.completedTasks = completedTasks; }
}
