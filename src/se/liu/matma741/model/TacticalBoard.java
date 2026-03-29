package se.liu.matma741.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents the 2D field on a physicall way. Handles
 * Home and Away {@link Team}s and it's active
 * {@link Formation}. Has access to both teams
 * {@link Player}s and the {@link Boll}.
 */
public class TacticalBoard
{
    private final Boll         boll     = new Boll();
    private final Team         homeTeam;
    private final Team         awayTeam;
    private final List<Player> homePlayers;
    private final List<Player> awayPlayers;
    private final List<Listener> listeners = new ArrayList<>();

    // Coordinates of the middle of the field (to the boll spawning).
    private static final int FIELD_MID_X_POS = 482;
    private static final int FIELD_MID_Y_POS = 482;

    public TacticalBoard(Team homeTeam, Team awayTeam) {
	this.homeTeam    = homeTeam;
	this.awayTeam    = awayTeam;
	this.homePlayers = homeTeam.getPlayers();
	this.awayPlayers = awayTeam.getPlayers();
	this.boll.setCoordPosition(FIELD_MID_X_POS, FIELD_MID_Y_POS);
    }

    public List<Player> getHomePlayers() { return homePlayers; }
    public List<Player> getAwayPlayers() { return awayPlayers; }
    public Team         getHomeTeam()    { return homeTeam; }
    public Team         getAwayTeam()    { return awayTeam; }
    public Boll         getBoll()        { return boll; }

    public void setHomeFormation(final String formationName) {
	homeTeam.setFormation(new Formation(formationName));
	notifyListeners();
    }

    public void setAwayFormation(final String formationName) {
	awayTeam.setFormation(new Formation(formationName));
	notifyListeners();
    }

    public void addListener(Listener l)    { listeners.add(l); }

    private void notifyListeners() {
	for (Listener l : listeners) {
	    l.boardChanged();
	}
    }
}