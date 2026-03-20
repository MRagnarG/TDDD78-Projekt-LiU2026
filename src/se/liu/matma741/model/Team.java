package se.liu.matma741.model;

import java.awt.*;
import java.util.List;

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
}
