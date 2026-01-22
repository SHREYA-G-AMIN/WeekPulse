package model;
import java.util.*;
import java.time.LocalDate;

public class WeeklyPlan {

    private int planId;
    private int userId;
    private LocalDate weekStart;
    private LocalDate weekEnd;
    private int totalHours;

    // Constructor (Create plan)
    public WeeklyPlan(int userId, LocalDate weekStart, LocalDate weekEnd, int totalHours) {
        this.userId = userId;
        this.weekStart = weekStart;
        this.weekEnd = weekEnd;
        this.totalHours = totalHours;
    }

    // Constructor (Fetch plan)
    public WeeklyPlan(int planId, int userId, LocalDate weekStart, LocalDate weekEnd, int totalHours) {
        this.planId = planId;
        this.userId = userId;
        this.weekStart = weekStart;
        this.weekEnd = weekEnd;
        this.totalHours = totalHours;
    }

    // Getters
    public int getPlanId() { return planId; }
    public int getUserId() { return userId; }
    public LocalDate getWeekStart() { return weekStart; }
    public LocalDate getWeekEnd() { return weekEnd; }
    public int getTotalHours() { return totalHours; }
}

