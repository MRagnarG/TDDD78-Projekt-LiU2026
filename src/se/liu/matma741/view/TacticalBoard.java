package se.liu.matma741.view;

import org.w3c.dom.Text;
import se.liu.matma741.model.Formation;
import se.liu.matma741.model.Player;
import se.liu.matma741.model.Position;
import se.liu.matma741.model.Team;

import java.awt.*;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class TacticalBoard
{
     // private Boll boll
     private Team homeTeam;
     private Team awayTeam;

    private List<Player> homePlayers = new ArrayList<>();;
    private List<Player> awayPlayers = new ArrayList<>();;

    public TacticalBoard(Team homeTeam, Team awayTeam) {
	this.homeTeam = homeTeam;
	this.homePlayers.addAll(homeTeam.getPlayers());

	this.awayTeam = awayTeam;
	this.awayPlayers.addAll(awayTeam.getPlayers());
    }

    public List<Player> getHomePlayers() {
	return homePlayers;
    }

    public List<Player> getAwayPlayers() {
	return awayPlayers;
    }

    public Team getHomeTeam() {
	return homeTeam;
    }

    public Team getAwayTeam() {
	return awayTeam;
    }
}
