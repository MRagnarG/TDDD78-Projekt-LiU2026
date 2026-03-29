package se.liu.matma741.model;

/**
 * Possible player positions used in a formation.
 *
 * <p>Each constant stores a full position name and a position group,
 * such as goalkeeper, defender, midfielder, or forward.</p>
 */
public enum Position {
    // CONSTANT_NAME( POSITION_FULL_NAME, POSITION_GROUP)
    // Used by Formation.loadSlots() via Position.valueOf(posName)
    GK ("Goalkeeper",           Group.GOALKEEPER),
    CB ("Centre-Back",          Group.DEFENDER),
    LB ("Left-Back",            Group.DEFENDER),
    RB ("Right-Back",           Group.DEFENDER),
    LWB("Left-Wing-Back",       Group.DEFENDER),
    RWB("Right-Wing-Back",      Group.DEFENDER),
    DM ("Defensive Midfielder", Group.MIDFIELDER),
    CM ("Central Midfielder",   Group.MIDFIELDER),
    LWM("Left Wide Midfielder", Group.MIDFIELDER),
    RWM("Right Wide Midfielder",Group.MIDFIELDER),
    AM ("Attacking Midfielder", Group.MIDFIELDER),
    LW ("Left Winger",          Group.FORWARD),
    RW ("Right Winger",         Group.FORWARD),
    ST ("Striker",              Group.FORWARD);

    /**
     * Represents the position category a position belongs to.
     */
    public enum Group {
        GOALKEEPER, DEFENDER, MIDFIELDER, FORWARD
    }

    private final String posName;
    private final Group  posGroup;

    Position(final String posName, final Group posGroup) {
        this.posName  = posName;
        this.posGroup = posGroup;
    }

    /**
     * Returns the full name of this position.
     *
     * @return the full position name
     */
    public String getPosName() {
        return posName;
    }

    /**
     * Returns the group this position belongs to.
     *
     * @return the position group
     */
    public Group getPosGroup() {
        return posGroup;
    }

    @Override public String toString() {
        return "Position{" + "posName='" + getPosName() + '\'' + ", posGroup=" + getPosGroup() + '}';
    }
}
