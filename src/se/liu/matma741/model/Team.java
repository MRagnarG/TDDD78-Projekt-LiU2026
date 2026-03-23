package se.liu.matma741.model;

import java.awt.*;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Team
{
    private final String name;
    private final Formation formation;
    private final List<Player> players;
    private final Color color;

    public Team(final String name, final Formation formation, final List<Player> players, final Color color) {
	validatePlayers(players);
	this.name = name;
	this.formation = formation;
	this.players = players;
	this.color = color;
    }

    private static void validatePlayers(List<Player> players) {
	if (players.size() != 11){
	    throw new IllegalArgumentException(
		    "A team must have exactly 11 players, got: " + players.size()
	    );
	}
    }

    public String getName() {
	return name;
    }

    public Formation getFormation() {
	return formation;
    }

    public List<Player> getPlayers() {
	return players;
    }

    public Color getColor() {
	return color;
    }

    public static Team getTestTeam(int i) {
	switch (i) {
	    case 1: {
		Map<String, Position> players = new LinkedHashMap<>();

		players.put("Ter Stegen", Position.GK);
		players.put("Daniel Alves", Position.RB);
		players.put("Piqué", Position.CB);
		players.put("Mascherano", Position.CB);
		players.put("Jordi Alba", Position.LB);
		players.put("Sergio Busquets", Position.DM);
		players.put("Xavi", Position.CM);
		players.put("Iniesta", Position.CM);
		players.put("Neymar", Position.LW);
		players.put("Luis Suárez", Position.ST);
		players.put("Lionel Messi", Position.RW);
		List<Map.Entry<String, Position>> entries = new ArrayList<>(players.entrySet());

		List<Position> positions = new ArrayList<>();
		List<Player> homePlayers = new ArrayList<>();
		for (int j = 0; j < 11; j++) {
		    Map.Entry<String, Position> entry = entries.get(j);
		    Player p = new Player(entry.getKey(), entry.getValue());
		    homePlayers.add(p);
		    positions.add(entry.getValue());
		}

		Formation fourfourthree = new Formation("433", positions);

		return new Team("Barcelona", fourfourthree, homePlayers, Color.blue);
	    }

	    case 2: {
		Map<String, Position> players = new LinkedHashMap<>();


		players.put("K. Navas", Position.GK);
		players.put("D. Carvajal", Position.RB);
		players.put("Pepe", Position.CB);
		players.put("Sérgio Ramos", Position.CB);
		players.put("Marcelo", Position.LB);
		players.put("Casemiro", Position.DM);
		players.put("Modric", Position.CM);
		players.put("Toni Kroos", Position.CM);
		players.put("Cristiano Ronaldo", Position.LW);
		players.put("Benzema", Position.ST);
		players.put("Bale", Position.RW);
		List<Map.Entry<String, Position>> entries = new ArrayList<>(players.entrySet());

		List<Position> positions = new ArrayList<>();
		List<Player> awayPlayers = new ArrayList<>();
		for (int j = 0; j < 11; j++) {
		    Map.Entry<String, Position> entry = entries.get(j);
		    Player p = new Player(entry.getKey(), entry.getValue());
		    awayPlayers.add(p);
		    positions.add(entry.getValue());
		}
		Formation fourfourthree = new Formation("433", positions);

		return new Team("Real Madrid", fourfourthree, awayPlayers, Color.LIGHT_GRAY);
	    }

	    default :
		System.out.println("Error : no such team.");
		return null;
	}
    }
}
