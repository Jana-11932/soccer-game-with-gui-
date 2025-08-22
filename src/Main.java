import soccer.play.*;
import soccer.event.*;
import javax.swing.*;
import java.util.*;

public class Main {

    public static void main(String[] args) {
        while (true) {
            League league = new League();
            List<Team> teams;

            
            String[] teamOptions = {"Static Data", "Dynamic Data"};
            int teamChoice = JOptionPane.showOptionDialog(null,
                    "Choose team mode:",
                    "Team Mode",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    teamOptions,
                    teamOptions[0]);


            if (teamChoice == 0) {
                league.addTeam(new Team("The Robins"));
                league.addTeam(new Team("The Hens"));
                league.addTeam(new Team("The Owls"));
                league.addTeam(new Team("The Swallows"));
                league.addTeam(new Team("The Crows"));
            } else {
                int numTeams = 0;
                while (true) {
                    String input = JOptionPane.showInputDialog("Enter number of teams (min 2):");
                    try {
                        numTeams = Integer.parseInt(input);
                        if (numTeams >= 2) break;
                        else JOptionPane.showMessageDialog(null, "Number must be 2 or more!");
                    } catch (Exception e) {
                        JOptionPane.showMessageDialog(null, "Invalid number! Try again.");
                    }
                }

                for (int i = 0; i < numTeams; i++) {
                    String name;
                    do {
                        name = JOptionPane.showInputDialog("Enter team name " + (i + 1) + ":");
                    } while (name == null || name.trim().isEmpty());
                    league.addTeam(new Team(name));
                }
            }

            teams = league.getTeams();

            for (int i = 0; i < teams.size(); i++) {
                for (int j = i + 1; j < teams.size(); j++) {
                    league.addGame(new Game(teams.get(i), teams.get(j)));
                }
            }

            String[] matchOptions = {"Random Results", "User Input"};
            int matchChoice = JOptionPane.showOptionDialog(null,
                    "Choose match mode:",
                    "Match Mode",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    matchOptions,
                    matchOptions[0]);

            if (matchChoice == 0) {
                league.playAllGames();
            } else {
                playGamesInteractiveGUI(league);
            }


            JTextArea tableArea = new JTextArea(20, 50);
            tableArea.setText("");
            tableArea.append("*** Soccer League Table ***\n\n");


            StringBuilder tableBuilder = new StringBuilder();
            for (Team rowTeam : teams) {
                tableBuilder.append(rowTeam.getName()).append(" | Points: ").append(rowTeam.getPoints())
                        .append(" | Goals: ").append(rowTeam.getGoals())
                        .append(" | Wins: ").append(rowTeam.getWins()).append("\n");
            }
            tableArea.append(tableBuilder.toString());
            tableArea.setEditable(false);
            JOptionPane.showMessageDialog(null, new JScrollPane(tableArea));


            StringBuilder summary = new StringBuilder("--- League Events Summary ---\n");
            Team finalWinner = teams.get(0);
            for (Team t : teams) {
                summary.append(t.getName())
                        .append(" -> Kickoffs = 5, Possessions = 8, Wins = ")
                        .append(t.getWins())
                        .append("\n");

                if (t.getWins() > finalWinner.getWins()) finalWinner = t;
            }

            summary.append("\n**** Final Winner: ").append(finalWinner.getName()).append(" ****");
            JOptionPane.showMessageDialog(null, summary.toString());


            int again = JOptionPane.showConfirmDialog(null, "Do you want to start again?", "Restart",
                    JOptionPane.YES_NO_OPTION);
            if (again != JOptionPane.YES_OPTION) {
                JOptionPane.showMessageDialog(null, "Goodbye, please don't visit again!");
                break;
            }
        }
    }


    private static void playGamesInteractiveGUI(League league) {
        Scanner sc = new Scanner(System.in);
        for (Game g : league.getGames()) {
            int homeGoals = -1, awayGoals = -1;

            while (true) {
                String input = JOptionPane.showInputDialog("Enter goals for " + g.getHome().getName() + ":");
                try {
                    homeGoals = Integer.parseInt(input);
                    if (homeGoals >= 0) break;
                } catch (Exception e) { }
                JOptionPane.showMessageDialog(null, "Invalid input! Enter a number >= 0.");
            }

            while (true) {
                String input = JOptionPane.showInputDialog("Enter goals for " + g.getAway().getName() + ":");
                try {
                    awayGoals = Integer.parseInt(input);
                    if (awayGoals >= 0) break;
                } catch (Exception e) { }
                JOptionPane.showMessageDialog(null, "Invalid input! Enter a number >= 0.");
            }

            g.playGame(homeGoals, awayGoals);


            if (homeGoals > awayGoals)
                JOptionPane.showMessageDialog(null, "Winner: " + g.getHome().getName());
            else if (awayGoals > homeGoals)
                JOptionPane.showMessageDialog(null, "Winner: " + g.getAway().getName());
            else
                JOptionPane.showMessageDialog(null, "The game is a draw.");
        }
    }
}
















