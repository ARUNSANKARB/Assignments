package casestudy.cricket;

import java.util.List;
import java.util.Map;

public class Main {

    public static void main(String[] args) {

        LeagueRepository repository = new LeagueRepository();

        List<Team> tList = repository.getAllTeams();
        List<Player> pList = repository.getAllPlayers();

        LeagueDao dao = new LeagueDaoImpl();

        // 1. Building map of Team ID to Players

        Map<Long, List<Player>> teamPlayers = dao.groupPlayersByTeam(tList, pList);

        for (Long id : teamPlayers.keySet()) {
            System.out.println("Team ID: " + id);
            System.out.println(teamPlayers.get(id));
        }

        // 2. Total runs by team

        Map<String, Integer> totals = dao.totalRunsByTeam(tList, pList);

        System.out.println("\nTotal Runs By Team:");

        for (String team : totals.keySet()) {
            System.out.println(team + " : " + totals.get(team));
        }

        // 3. Getting Top scorer of the league

        Player topScorer = dao.getTopScorer(pList);

        System.out.println("\nTop Scorer: " + topScorer);

        // 4. Winning team

        String winner = dao.getWinningTeam(totals);

        System.out.println("\nWinning Team: " + winner);

        // 5. Teams having no players

        System.out.println("\nTeams With No Players:");

        for (Long id : teamPlayers.keySet()) {
            if (teamPlayers.get(id).isEmpty()) {
                System.out.println(tList.get((int) (id - 1)).getName());
            }
        }

        // 6. Bonus: Top scorer of each team

        System.out.println("\nTop Scorer Of Each Team:");

        for (Long id : teamPlayers.keySet()) {

            List<Player> players = teamPlayers.get(id);

            if (!players.isEmpty()) {
                Player player = dao.getTopScorer(players);
                System.out.println(player.getTeam().getName() + " : " + player);
            }
        }
    }
}