package se.liu.matma741.model;

import java.util.Arrays;
import java.util.EnumMap;

public enum Position
{
    GK, CB, LB, RB, LWB, RWB, DM, CM, LWM, RWM, AM, LW, RW, ST;

    public enum Group{
	GOALKEEPER, DEFENDER, MIDFIELDER, FORWARD
    }

    private static final EnumMap<Position, String> POSITION_NAMES = new EnumMap<>(Position.class);
    private static final EnumMap<Position, Group> POSITION_GROUPS = new EnumMap<>(Position.class);

    static {
	POSITION_NAMES.put(GK, "Goalkeeper");
	POSITION_NAMES.put(CB, "Centre-Back");
	POSITION_NAMES.put(LB, "Left-Back");
	POSITION_NAMES.put(RB, "Right-Back");
	POSITION_NAMES.put(LWB, "Left-Wing-Back");
	POSITION_NAMES.put(RWB, "Right-Wing-Back");
	POSITION_NAMES.put(DM, "Defensive Midfielder");
	POSITION_NAMES.put(CM, "Central Midfielder");
	POSITION_NAMES.put(LWM, "Left Wide Midfielder");
	POSITION_NAMES.put(RWM, "Right Wide Midfielder");
	POSITION_NAMES.put(AM, "Attacking Midfielder");
	POSITION_NAMES.put(LW,  "Left Winger");
	POSITION_NAMES.put(RW,  "Right Winger");
	POSITION_NAMES.put(ST, "Striker");

	POSITION_GROUPS.put(GK, Group.GOALKEEPER);
	POSITION_GROUPS.put(CB, Group.DEFENDER);
	POSITION_GROUPS.put(LB, Group.DEFENDER);
	POSITION_GROUPS.put(RB, Group.DEFENDER);
	POSITION_GROUPS.put(LWB, Group.DEFENDER);
	POSITION_GROUPS.put(RWB, Group.DEFENDER);
	POSITION_GROUPS.put(DM, Group.MIDFIELDER);
	POSITION_GROUPS.put(CM, Group.MIDFIELDER);
	POSITION_GROUPS.put(LWM, Group.MIDFIELDER);
	POSITION_GROUPS.put(RWM, Group.MIDFIELDER);
	POSITION_GROUPS.put(AM, Group.MIDFIELDER);
	POSITION_GROUPS.put(LW,  Group.FORWARD);
	POSITION_GROUPS.put(RW,  Group.FORWARD);
	POSITION_GROUPS.put(ST, Group.FORWARD);
    }

    public String getPosName() {
	return POSITION_NAMES.get(this);
    }

    public Group getPosGroup() {
	return POSITION_GROUPS.get(this);
    }
}
