package se.liu.matma741.model;

public class Boll implements Positionable
{

    private int xPos;
    private int yPos;

    public Boll(){}

    @Override public int getX() {
	return xPos;
    }

    @Override public int getY() {
	return yPos;
    }

    @Override public void setCoordPosition(final int x, final int y) {
	this.xPos = x;
	this.yPos = y;
    }

    @Override public boolean isInPosition(final int x, final int y) {
	return Math.abs(x - getX()) <= 5 && Math.abs(y - getY()) <= 5;
    }
}
