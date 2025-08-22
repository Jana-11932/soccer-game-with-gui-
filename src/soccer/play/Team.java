package soccer.play;

public class Team implements Comparable<Team>, IDisplayDataItem {
    private String name;
    private int points;
    private int goals;
    private int wins;

    private int kickoffs;
    private int possessions;

    public Team(String name) {
        this.name = name;
        this.points = 0;
        this.goals = 0;
        this.kickoffs = 0;
        this.possessions = 0;
    }

    public String getName() {
        return name;
    }
    public int getPoints() { return points; }
    public int getGoals() { return goals; }
    public int getKickoffs() { return kickoffs; }
    public int getPossessions() { return possessions; }
    public void addWin() { wins++; }
    public int getWins() { return wins; }

    public void addPoints(int p) { points += p; }
    public void addGoals(int g) { goals += g; }
    public void addKickoffs(int k) { kickoffs += k; }
    public void addPossessions(int p) { possessions += p; }


    public String toString() {
        return name;
    }


    public int compareTo(Team other) {
        return this.name.compareTo(other.name);
    }

    public boolean isDetailAvailable() {
        return true;
    }

    public String getDisplayDetail() {
        return name;
    }

    public int getID() {
        return name.hashCode();
    }

    public String getDetailType() {
        return "Team";
    }
}


