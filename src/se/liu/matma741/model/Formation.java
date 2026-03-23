package se.liu.matma741.model;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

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
	if (positions.size() != 11) { // Checks for valid player amount.
	    throw new IllegalArgumentException(
		    "A formation must have exactly 11 positions, got: "
		    + positions.size());
	}

	EnumMap<Position.Group, Integer> groupCount = new EnumMap<>(Position.Group.class);

	for (Position.Group group : Position.Group.values()) {
	    // Insert each position group on the EnumMap and set's it's
	    // initial count to 0.
	    groupCount.put(group, 0);
	}

	for (Position p : positions) {
	    // For each position on the Formation positions, add 1 to the
	    // position grup it belongs.
	    Position.Group posGroup = p.getPosGroup();
	    groupCount.put(posGroup, groupCount.get(posGroup) + 1);
	}

	if (groupCount.get(Position.Group.GOALKEEPER) != 1) { // Checks at least 1 goalkeeper.
	    throw new IllegalArgumentException("Formation must have exactly 1 goalkeeper.");
	}

	for (Position.Group group : Position.Group.values()) {
	    // Checks at least one player per positional group.
	    if (groupCount.get(group) == 0) {
		throw new IllegalArgumentException(
			"Formation must have at least 1 player in every group," +
			" missing : " + group);
	    }
	}
    }

    @Override public String toString() {
	return "Formation{" + "name: '" + name +
	       '\'' + ", positions: " + positions + '}';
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

    public Map<String, Object> getFormation() throws IOException {
	String json = Files.readString(
		Path.of("src", "se", "liu", "matma741", "data", this.name + ".json")
	);

	Gson gson = new Gson();

	// So Gson knows this JSON should become Map<String, Object>.
	Type type = new TypeToken<Map<String, Object>>() {}.getType();

	return gson.fromJson(json, type);
    }

}
