package se.liu.matma741.model;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Represents a football formation used by a {@link Team}
 * on the {@link TacticalBoard}.
 */
public class Formation
{
    /**
     * Number of slots in a formation.
     */
    private static final int SLOT_COUNT  = 11;

    // Left and right limits of the pitch in x-coordinates.
    private static final int FIELD_LEFT  = 105;
    private static final int FIELD_RIGHT = 856;

    private final String name;

    /**
     * Creates a formation with the given name.
     *
     * @param name the formation name, for example "433"
     */
    public Formation(final String name) {
	this.name = name;
    }

    /**
     * Returns the name of this formation.
     *
     * @return the formation name
     */
    public String getName() { return name; }

    @Override public String toString() {
	return "Formation{name='" + name + "'}";
    }

    /**
     * Assigns each player a position and coordinates based on this formation's slots.
     * If mirrored is true, the x-coordinates are flipped to the opposite side of the field.
     *
     * @param players  the list of players to position
     * @param mirrored whether to mirror the formation horizontally
     * @throws IOException if the formation's JSON file cannot be read
     */
    public void applyPositions(final List<Player> players,
			       final boolean mirrored) throws IOException
    {
	List<Slot> slots = loadSlots();

	for (int i = 0; i < players.size() && i < slots.size(); i++) {
	    Slot slot = slots.get(i);
	    players.get(i).setCoordPosition(applyMirror(slot.x, mirrored), slot.y);
	    players.get(i).setPositionLabel(slot.position);
	}
    }

    /**
     * Returns the mirrored x-coordinate if mirrored is true,
     * otherwise returns the original x-coordinate unchanged.
     * Uses the formula FIELD_LEFT + FIELD_RIGHT - x to reflect
     * the position across the horizontal part of the field.
     *
     * @param x the original x-coordinate
     * @param mirrored whether to mirror the x-coordinate
     * @return the mirrored or original x-coordinate
     */
    private static int applyMirror(final int x, final boolean mirrored) {
	return mirrored ? FIELD_LEFT + FIELD_RIGHT - x : x;
    }


    /**
     * Loads the formation slots from the JSON file that matches this formations
     * name.
     *
     * @return a list of slots in the order they appear in the file
     * @throws IOException if the file cannot be read
     * @throws IllegalStateException if the file does not contain exactly 11 slots
     */
    @SuppressWarnings("unchecked")
    private List<Slot> loadSlots() throws IOException {
	String json = Files.readString(
		Path.of("src", "se", "liu", "matma741", "data", "formations", this.name + ".json"));

	Gson gson = new Gson();

	// Tell Gson to convert the JSON as a Map<String, Object>,
	// using TypeToken to preserve generic type info at runtime.
	Type type = new TypeToken<Map<String, Object>>() {}.getType();

	// Convert the JSON string into a nested Map representing the file.
	Map<String, Object> jsonMap = gson.fromJson(json, type);

	Map<String, Object> formationData  = (Map<String, Object>) jsonMap.get(this.name);
	List<Map<String, Object>> rawSlots = (List<Map<String, Object>>) formationData.get("slots");

	// Check if the formation on the file is valid.
	if (rawSlots.size() != SLOT_COUNT) {
	    throw new IllegalStateException(
		    "Formation '" + name + "' has " + rawSlots.size() +
		    " slots, expected " + SLOT_COUNT);
	}

	// Convert each raw slot data into a Slot type object and
	// group them into a list.
	List<Slot> slots = new ArrayList<>(SLOT_COUNT);
	for (Map<String, Object> raw : rawSlots) {
	    String posName = (String) raw.get("position");
	    int x = ((Number) raw.get("x")).intValue();
	    int y = ((Number) raw.get("y")).intValue();
	    slots.add(new Slot(Position.valueOf(posName), x, y));
	}
	return slots;
    }

    /**
     * Represents one slot in a formation file.
     *
     * <p>A slot contains the position label and the coordinates where a
     * player assigned to that slot should be placed on the field.</p>
     */
    private static final class Slot {
	private final Position position;
	private final int x;
	private final int y;

	private Slot(final Position position, final int x, final int y) {
	    this.position = position;
	    this.x = x;
	    this.y = y;
	}
    }
}