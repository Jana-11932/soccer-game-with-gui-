package soccer.play;

public class Game {
    private Team home;
    private Team away;
    private int homeGoals;
    private int awayGoals;
    private boolean finished = false;

    public Game(Team home, Team away) {
        this.home = home;
        this.away = away;
    }

    public void playGame(int homeGoals, int awayGoals)
    {
        this.homeGoals = homeGoals;
        this.awayGoals = awayGoals;
        finished = true;


        home.addGoals(homeGoals);
        away.addGoals(awayGoals);

        if (homeGoals > awayGoals) {
            home.addPoints(3);
            home.addWin();
        } else if (awayGoals > homeGoals) {
            away.addPoints(3);
            away.addWin();
        } else {
            home.addPoints(1);
            away.addPoints(1);
        }
    }

    public void playRandom()
    {
        int homeGoals = (int) (Math.random() * 4);
        int awayGoals = (int) (Math.random() * 4);
        playGame(homeGoals, awayGoals);
    }

    public boolean isFinished() {
        return finished;
    }

    public Team getHome() {
        return home;
    }
    public Team getAway() {
        return away;
    }

    public String getScore(Team t1, Team t2)
    {
        if (!finished) {
            return "-";
        }
        if (t1 == home && t2 == away) {
            return homeGoals + " - " + awayGoals;
        }
        else if (t1 == away && t2 == home) {
            return awayGoals + " - " + homeGoals;
        }
        return "-";
    }
}






