package se.liu.matma741.model;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class Player implements Positionable
{
    private String   name;
    private Position positionLabel = null; // set by Formation.applyPositions, read-only in the UI
    private int  xPos;
    private int  yPos;

    public Player(final String name) {
	this.name = name;
    }

    public String getName()            { return name; }
    public void   setName(String name) { this.name = name; }

    public Position getPositionLabel() { return positionLabel; }
    void setPositionLabel(final Position label) { this.positionLabel = label; }

    @Override public int getX() { return xPos; }
    @Override public int getY() { return yPos; }

    @Override public void setCoordPosition(final int x, final int y) {
	this.xPos = x;
	this.yPos = y;
    }

    @Override public boolean isInPosition(final int x, final int y) {
	return Math.abs(x - getX()) <= 10 && Math.abs(y - getY()) <= 10;
    }

    @Override public String toString() {
	return "Player{name='" + name + "', label=" + positionLabel + '}';
    }
}
