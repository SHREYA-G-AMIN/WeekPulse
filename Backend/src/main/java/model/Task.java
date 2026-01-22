package model;
import java.time.LocalDate;

public class Task {

    private int subtopicId;
    private int userId;
    private LocalDate dateAssigned;
    private int hours;
    private String status;

    public Task(int subtopicId, int userId, LocalDate dateAssigned, int hours) {
        this.subtopicId = subtopicId;
        this.userId = userId;
        this.dateAssigned = dateAssigned;
        this.hours = hours;
        this.status = "PENDING";
    }

    public int getSubtopicId() { return subtopicId; }
    public int getUserId() { return userId; }
    public LocalDate getDateAssigned() { return dateAssigned; }
    public int getHours() { return hours; }
    public String getStatus() { return status; }
}

