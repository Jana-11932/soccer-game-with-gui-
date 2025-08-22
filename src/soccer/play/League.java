package soccer.play;

import java.util.*;

public class League {
    private List<Team> teams = new ArrayList<>();
    private List<Game> games = new ArrayList<>();

    public void addTeam(Team t) {
        teams.add(t);
    }
    public void addGame(Game g) {
        games.add(g);
    }
    public List<Team> getTeams() {
        return teams;
    }
    public List<Game> getGames() {
        return games;
    }


    public void playAllGames() {
        for (Game g : games)
        {
            if (!g.isFinished()) g.playRandom();
        }
    }
    public void playAllGamesInteractive() {
        Scanner sc = new Scanner(System.in);
        for (Game g : games) {
            if (!g.isFinished()) {
                int homeGoals = -1, awayGoals = -1;

                System.out.println("Enter result for: " + g.getHome().getName() + " vs " + g.getAway().getName());


                while (true) {
                    System.out.print(g.getHome().getName() + " goals: ");
                    if (sc.hasNextInt()) {
                        homeGoals = sc.nextInt();
                        sc.nextLine();
                        if (homeGoals >= 0) break;
                    } else {
                        sc.nextLine();
                    }
                    System.out.println("Invalid input! Please enter a number 0 or greater.");
                }


                while (true) {
                    System.out.print(g.getAway().getName() + " goals: ");
                    if (sc.hasNextInt()) {
                        awayGoals = sc.nextInt();
                        sc.nextLine();
                        if (awayGoals >= 0) break;
                    } else {
                        sc.nextLine();
                    }
                    System.out.println("Invalid input! Please enter a number 0 or greater.");
                }

                g.playGame(homeGoals, awayGoals);


                if (homeGoals > awayGoals) {
                    System.out.println("Winner: " + g.getHome().getName());
                } else if (awayGoals > homeGoals) {
                    System.out.println("Winner: " + g.getAway().getName());
                } else {
                    System.out.println("The game is a draw.");
                }

                System.out.println();
            }
        }
    }




    public void showTable() {
        int n = teams.size();

        StringBuilder sb = new StringBuilder();
        sb.append("---------------------------------------------------------------\n");

        sb.append(String.format("soccer game....", ""));
        for (Team t : teams) {
            sb.append("| ").append(t.getName()).append(" ");
        }
        sb.append("| Points | Goals |\n");
        sb.append("---------------------------------------------------------------\n");

        for (Team rowTeam : teams) {
            sb.append(rowTeam.getName()).append(" ");
            for (Team colTeam : teams) {
                if (rowTeam == colTeam) {
                    sb.append("| X ");
                }
                else {
                    Game g = findGame(rowTeam, colTeam);
                    if (g != null && g.isFinished()) {
                        sb.append("| ").append(g.getScore(rowTeam, colTeam)).append(" ");
                    } else {
                        sb.append("| - ");
                    }
                }
            }
            sb.append("| ").append(rowTeam.getPoints()).append(" ");
            sb.append("| ").append(rowTeam.getGoals()).append(" |\n");
            sb.append("---------------------------------------------------------------\n");
        }

        System.out.print(sb.toString());
    }

    private Game findGame(Team t1, Team t2) {
        for (Game g : games)
        {
            if ((g.getHome() == t1 && g.getAway() == t2) || (g.getHome() == t2 && g.getAway() == t1)) {
                return g;
            }
        }
        return null;
    }
}







