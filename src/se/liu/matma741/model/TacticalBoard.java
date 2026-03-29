package se.liu.matma741.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents the tactical board of the application.
 *
 * <p>The board stores the home team, the away team, their players,
 * the ball, and registered listeners that are notified when the
 * board state changes.</p>
 */
public class TacticalBoard
{
    private final Ball ball = new Ball();
    private final Team         homeTeam;
    private final Team         awayTeam;
    private final List<Player> homePlayers;
    private final List<Player> awayPlayers;
    private final List<Listener> listeners = new ArrayList<>();

    // Coordinates of the middle of the field (for the ball spawning).
    private static final int FIELD_MID_X_POS = 482;
    private static final int FIELD_MID_Y_POS = 290;

    /**
     * Creates a tactical board with a home team and an away team.
     *
     * @param homeTeam the home team
     * @param awayTeam the away team
     */
    public TacticalBoard(Team homeTeam, Team awayTeam) {
	this.homeTeam    = homeTeam;
	this.awayTeam    = awayTeam;
	this.homePlayers = homeTeam.getPlayers();
	this.awayPlayers = awayTeam.getPlayers();
	this.ball.setCoordPosition(FIELD_MID_X_POS, FIELD_MID_Y_POS);
    }

    public List<Player> getHomePlayers() { return homePlayers; }
    public List<Player> getAwayPlayers() { return awayPlayers; }
    public Team         getHomeTeam()    { return homeTeam; }
    public Team         getAwayTeam()    { return awayTeam; }
    public Ball getBall()        { return ball; }

    /**
     * Changes the home team's formation and notifies listeners.
     *
     * @param formationName the new formation name
     */
    public void setHomeFormation(final String formationName) {
	homeTeam.setFormation(new Formation(formationName));
	notifyListeners();
    }

    /**
     * Changes the away team's formation and notifies listeners.
     *
     * @param formationName the new formation name
     */
    public void setAwayFormation(final String formationName) {
	awayTeam.setFormation(new Formation(formationName));
	notifyListeners();
    }

    /**
     * Registers a listener that will be notified when the board changes.
     *
     * @param l the listener to add
     */
    public void addListener(Listener l)    { listeners.add(l); }

    private void notifyListeners() {
	for (Listener l : listeners) {
	    l.boardChanged();
	}
    }
}