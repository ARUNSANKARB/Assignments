package casestudy.cricket;

import java.util.*;

public class LeagueDaoImpl implements LeagueDao {

    @Override
    public List<Player> getPlayersByTeam(List<Player> pList, long teamId) {

        List<Player> list = new ArrayList<>();

        for (Player p : pList) {
            if (p.getTeam().getId() == teamId) {
                list.add(p);
            }
        }

        return list;
    }

    @Override
    public Map<Long, List<Player>> groupPlayersByTeam(List<Team> tList, List<Player> pList) {

        Map<Long, List<Player>> map = new LinkedHashMap<>();

        for (Team t : tList) {
            map.put(t.getId(), getPlayersByTeam(pList, t.getId()));
        }

        return map;
    }

    @Override
    public Map<String, Integer> totalRunsByTeam(List<Team> tList, List<Player> pList) {

        Map<String, Integer> map = new LinkedHashMap<>();

        for (Team t : tList) {

            int total = 0;

            for (Player p : pList) {
                if (p.getTeam().getId() == t.getId()) {
                    total += p.getRuns();
                }
            }

            map.put(t.getName(), total);
        }

        return map;
    }

    @Override
    public Player getTopScorer(List<Player> pList) {

        if (pList.isEmpty()) {
            return null;
        }

        Player topScorer = pList.get(0);

        for (Player p : pList) {
            if (p.getRuns() > topScorer.getRuns()) {
                topScorer = p;
            }
        }

        return topScorer;
    }

    @Override
    public String getWinningTeam(Map<String, Integer> totals) {

        if (totals.isEmpty()) {
            return null;
        }

        String winningTeam = null;
        int maxRuns = Integer.MIN_VALUE;

        for (String team : totals.keySet()) {

            if (totals.get(team) > maxRuns) {
                maxRuns = totals.get(team);
                winningTeam = team;
            }
        }

        return winningTeam;
    }
}