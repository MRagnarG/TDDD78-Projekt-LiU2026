package se.liu.matma741.view;

import se.liu.matma741.model.Player;
import se.liu.matma741.model.Team;

import java.util.List;

public class TacticalBoard
{
     private int height;
     private int width;
     private List<Player> players;
     // private Boll boll
     private List<Team> teams;

    public TacticalBoard(final int height, final int width, final List<Player> players, final List<Team> teams) {
	this.height = height;
	this.width = width;
	this.players = players;
	this.teams = teams;
    }
}
