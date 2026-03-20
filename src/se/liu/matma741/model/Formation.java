package se.liu.matma741.model;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;

public class Formation
{
    private final String name;
    private final List<Position> positions;

    public Formation(final String name, final List<Position> positions) {
	validatePositions(positions);
	this.name = name;
	this.positions = new ArrayList<>(positions);
    }

    private static void validatePositions(final List<Position> positions) {
	if (positions.size() != 11) {
	    throw new IllegalArgumentException(
		    "A formation must have exactly 11 positions, got: "
		    + positions.size());
	}

	EnumMap<Position.Group, Integer> groupCount = new EnumMap<>(Position.Group.class);

	for (Position.Group group : Position.Group.values()) {
	    groupCount.put(group, 0);
	}

	for (Position p : positions) {
	    Position.Group posGroup = p.getPosGroup();
	    groupCount.put(posGroup, groupCount.get(posGroup) + 1);
	}

	if (groupCount.get(Position.Group.GOALKEEPER) != 1) {
	    throw new IllegalArgumentException("Formation must have exactly 1 goalkeeper.");
	}

	for (Position.Group group : Position.Group.values()) {
	    if (groupCount.get(group) == 0) {
		throw new IllegalArgumentException(
			"Formation must have at least 1 player in every group," +
			" missing : " + group);
	    }
	}
    }

    @Override public String toString() {
	return "Formation{" + "name: '" + name + '\'' + ", positions: " + positions + '}';
    }

    public String getName() {
	return name;
    }

    public List<Position> getPositions() {
	return positions;
    }

    public List<Position> getPositionsByGroup(final Position.Group group) {
	List<Position> result = new ArrayList<>();
	for (Position p : positions) {
	    if (p.getPosGroup() == group) {
		result.add(p);
	    }
	}
	return result;
    }

}
