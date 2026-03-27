package se.liu.matma741.model;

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

    public enum Group {
        GOALKEEPER, DEFENDER, MIDFIELDER, FORWARD
    }

    private final String posName;
    private final Group  posGroup;

    Position(final String posName, final Group posGroup) {
        this.posName  = posName;
        this.posGroup = posGroup;
    }

    public String getPosName()  { return posName; }
    public Group  getPosGroup() { return posGroup; }

}
