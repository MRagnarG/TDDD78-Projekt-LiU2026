package se.liu.matma741.model;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class Player implements Drawable, Positionable
{
    private final String name;
    private List<Position> positions;
    private int xPos;
    private int yPos;

    public Player(final String name, final Position position) {
	this.name = name;
	this.positions = new ArrayList<>();
	positions.add(position);
    }

    public Player(final String name, final List<Position> positions) {
	this.name = name;
	this.positions = new ArrayList<>(positions);
    }

    public void addPosition(Position position){
	this.positions.add(position);
    }

    public String getName() {
	return name;
    }

    public List<Position> getPositions() {
	return positions;
    }

    @Override public String toString() {
	return "Player{" + "name: '" + name + '\'' +
	       ", positions: " + positions + '}';
    }

    public static void main(String[] args){
	Player player1 = new Player("Messi", Position.LW);
	player1.addPosition(Position.ST);
	player1.addPosition(Position.AM);
	System.out.println(player1);
    }

    @Override public void draw(final Graphics2D g) {

    }

    @Override public int getX() {
	return 0;
    }

    @Override public int getY() {
	return 0;
    }

    @Override public void setPosition(final int x, final int y) {

    }
}
