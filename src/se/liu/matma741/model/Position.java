package se.liu.matma741.model;

/**
 * Enum each possibe position on a formation. It's primarly key is
 * the abreviation of the position name, but the full position
 * name is possible to be accessed by getPosName. Each position
 * belongs to a position group, ex.: DEFENDER, MIDFIELDER, etc.
 */
public enum Position {
    // CONSTANT_NAME( POSITION_FULL_NAME, POSITION_GROUP)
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
     * Represents the position Group. Used primarly to create teams,
     * formations and organize them on the field.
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

}
