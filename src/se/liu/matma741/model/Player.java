package se.liu.matma741.model;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class Player implements Positionable
{
    private final String name;
    private Position primaryPos;
    private List<Position> secondaryPos = new ArrayList<>();
    private int xPos;
    private int yPos;

    public Player(final String name, final Position primaryPos) {
	this.name = name;
	this.primaryPos = primaryPos;
    }

    public Player(final String name, final Position primaryPos, final List<Position> secondaryPos) {
	this.name = name;
	this.primaryPos = primaryPos;
	this.secondaryPos = new ArrayList<>(secondaryPos);
    }

    public Position getPrimaryPos() {
	return primaryPos;
    }

    public List<Position> getSecondaryPos() {
	return secondaryPos;
    }

    @Override public String toString() {
	return "Player{" + "name= '" + name + '\'' + ", primaryPos= " + primaryPos + ", secondaryPos= " + secondaryPos + '}';
    }

    public void addPosition(Position position){
	this.secondaryPos.add(position);
    }

    public String getName() {
	return name;
    }


    public static void main(String[] args){
	Player player1 = new Player("Messi", Position.LW);
	player1.addPosition(Position.ST);
	player1.addPosition(Position.AM);
	System.out.println(player1);
    }

    @Override public int getX() {
	return xPos;
    }

    @Override public int getY() {
	return yPos;
    }

    @Override public void setPosition(final int x, final int y) {
	this.xPos = x;
	this.yPos = y;
    }
}
