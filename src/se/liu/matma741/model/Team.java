package se.liu.matma741.model;

import java.awt.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a football team on the {@link TacticalBoard}.
 * Has a {@link Formation}, it's {@link Player}s and a Color.
 */
public class Team
{
    private static final int PLAYER_COUNT = 11;

    private final String        name;
    private       Formation     formation;
    private final List<Player>  players;
    private final Color         color;
    private final boolean       mirrored;

    public Team(final String name, final Formation formation,
		final List<Player> players, final Color color,
		final boolean mirrored)
    {
	// Check if team size is valid.
	if (players.size() != PLAYER_COUNT) {
	    throw new IllegalArgumentException(
		    "A team must have exactly " + PLAYER_COUNT + " players, got: " + players.size());
	}
	this.name      = name;
	this.formation = formation;
	this.players   = new ArrayList<>(players);
	this.color     = color;
	this.mirrored  = mirrored;

	applyFormation();
    }

    public Formation    getFormation(){ return formation; }
    public List<Player> getPlayers()  { return players; }
    public Color        getColor()    { return color; }

    public void setFormation(final Formation formation) {
	this.formation = formation;
	applyFormation();
    }

    /**
     * Applies the current formation to the players in the team.
     * If the formation's JSON file cannot be read, an error
     * message is printed and the players keep their previous positions.
     */
    private void applyFormation() {
	try {
	    formation.applyPositions(players, mirrored);
	} catch (IOException e) {
	    System.err.println("Could not load formation positions for '"
			       + name + "': " + e.getMessage());
	}
    }

    public static Team getTestTeam(final Color color, String formation, final boolean mirrored) {
	List<Player> players = new ArrayList<>();
	players.add(new Player("Player 1"));
	players.add(new Player("Player 2"));
	players.add(new Player("Player 3"));
	players.add(new Player("Player 4"));
	players.add(new Player("Player 5"));
	players.add(new Player("Player 6"));
	players.add(new Player("Player 7"));
	players.add(new Player("Player 8"));
	players.add(new Player("Player 9"));
	players.add(new Player("Player 10"));
	players.add(new Player("Player 11"));

	return new Team("Team", new Formation(formation), players, color, mirrored);
    }
}