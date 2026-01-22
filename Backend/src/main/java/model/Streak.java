package model;
public class Streak {
    private int streakId;
    private int userId;
    private int currentStreak;
    private int longestStreak;
    private String lastCompletedDate;

    public Streak(int userId) {
        this.userId = userId;
        this.currentStreak = 0;
        this.longestStreak = 0;
    }

    public int getUserId() { return userId; }
    public int getCurrentStreak() { return currentStreak; }
    public int getLongestStreak() { return longestStreak; }
    public String getLastCompletedDate() { return lastCompletedDate; }

    public void setCurrentStreak(int currentStreak) { this.currentStreak = currentStreak; }
    public void setLongestStreak(int longestStreak) { this.longestStreak = longestStreak; }
    public void setLastCompletedDate(String date) { this.lastCompletedDate = date; }
}
