package se.liu.matma741.model;

import se.liu.matma741.model.Boll;
import se.liu.matma741.model.Formation;
import se.liu.matma741.model.Listener;
import se.liu.matma741.model.Player;
import se.liu.matma741.model.Team;

import java.util.ArrayList;
import java.util.List;

public class TacticalBoard
{
    private final Boll         boll     = new Boll();
    private final Team         homeTeam;
    private final Team         awayTeam;
    private final List<Player> homePlayers;
    private final List<Player> awayPlayers;
    private final List<Listener> listeners = new ArrayList<>();

    public TacticalBoard(Team homeTeam, Team awayTeam) {
	this.homeTeam    = homeTeam;
	this.awayTeam    = awayTeam;
	this.homePlayers = homeTeam.getPlayers();
	this.awayPlayers = awayTeam.getPlayers();
	this.boll.setCoordPosition(482, 290);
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
    public void removeListener(Listener l) { listeners.remove(l); }

    private void notifyListeners() {
	for (Listener l : listeners) {
	    l.boardChanged();
	}
    }
}