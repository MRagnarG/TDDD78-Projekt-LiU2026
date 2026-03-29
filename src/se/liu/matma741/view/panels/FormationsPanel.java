package se.liu.matma741.view.panels;

import se.liu.matma741.model.Listener;
import se.liu.matma741.model.TacticalBoard;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Stream;

/**
 * Displays the formation controls on the right side of the window.
 *
 * <p>This panel shows the available formations for the home and away
 * teams and lets the user select which formation to apply.</p>
 */
public class FormationsPanel extends JPanel implements Listener
{

    private static final Path FORMATIONS_DIR =
	    Path.of("src", "se", "liu", "matma741", "data", "formations");


    private static final Color BACKGROUND_COLOR = new Color(18, 18, 22);
    private static final Color LIST_BACKGROUND_COLOR = new Color(26, 26, 32);
    private static final Color FOREGROUND_COLOR = new Color(210, 210, 215);
    private static final Color SELECTION = new Color(60, 100, 180);

    private final TacticalBoard board;
    private final JList<String> homeFormations;
    private final JList<String> awayFormations;

    /**
     * Creates a panel with formation lists for the home and away teams.
     *
     * @param board the tactical board connected to this panel
     */
    public FormationsPanel(final TacticalBoard board) {
	this.board = board;

	setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
	setBackground(BACKGROUND_COLOR);
	setBorder(new EmptyBorder(12, 10, 12, 10));

	List<String> formations = loadFormationNames();

	homeFormations = buildList(formations);
	awayFormations = buildList(formations);

	// Pre-select the current formation for each team
	selectInList(homeFormations, board.getHomeTeam().getFormation().getName());
	selectInList(awayFormations, board.getAwayTeam().getFormation().getName());

	// When the user finishes selecting a formation in the home/away list,
	// apply it to the home team on the board.
	homeFormations.addListSelectionListener(e -> {
	    if (!e.getValueIsAdjusting() && homeFormations.getSelectedValue() != null) {
		this.board.setHomeFormation(homeFormations.getSelectedValue());
	    }
	});
	awayFormations.addListSelectionListener(e -> {
	    if (!e.getValueIsAdjusting() && awayFormations.getSelectedValue() != null) {
		this.board.setAwayFormation(awayFormations.getSelectedValue());
	    }
	});

	board.addListener(this);

	add(Box.createVerticalStrut(15));
	add(sectionLabel("HOME FORMATION"));
	add(Box.createVerticalStrut(6));
	add(scrollFor(homeFormations));
	add(Box.createVerticalStrut(150));
	add(sectionLabel("AWAY FORMATION"));
	add(Box.createVerticalStrut(6));
	add(scrollFor(awayFormations));
    }

    @Override public void boardChanged() {
	selectInList(homeFormations, board.getHomeTeam().getFormation().getName());
	selectInList(awayFormations, board.getAwayTeam().getFormation().getName());
    }

    /**
     * Loads all available formation names from the formations directory.
     * Returns an sorted list of formation names without the .json in the name.
     * Returns an empty list if the directory cannot be read.
     *
     * @return a sorted list of formation names, e.g. ["352", "433", "442"]
     */
    private static List<String> loadFormationNames() {
	// Create an empty list to store the formation names
	List<String> formationNames = new ArrayList<>();

	try  (Stream<Path> stream = Files.list(FORMATIONS_DIR)) {
	    // Get all files in the formations directory
	    List<Path> allFiles = stream.toList();

	    // Loop through each file
	    for (Path file : allFiles) {

		// Only add the file if it ends with .json
		if (file.toString().endsWith(".json")) {

		    // Get just the filename without the folder path, ex.: "442.json"
		    String fileName = file.getFileName().toString();

		    // Remove the .json extension so we just get the name, ex.: "442"
		    String formationName = fileName.replace(".json", "");

		    formationNames.add(formationName);
		}
	    }

	    // Sort the list alphabetically before returning
	    Collections.sort(formationNames);

	} catch (IOException e) {
	    // If the directory could not be read, print an error and return an empty list
	    System.err.println("Could not read formations directory: " + e.getMessage());
	    return List.of();
	}

	return formationNames;
    }

    /**
     * Creates and styles a list for showing formation names.
     *
     * @param items the formation names to include in the list
     * @return a configured list component
     */
    private JList<String> buildList(final List<String> items) {
	// Convert the list to an array because JList wants an array
	String[] itemArray = new String[items.size()];
	for (int i = 0; i < items.size(); i++) {
	    itemArray[i] = items.get(i);
	}

	// Create the list
	JList<String> list = new JList<>(itemArray);

	// Only allow one item to be selected at a time
	list.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

	// Set colors
	list.setBackground(LIST_BACKGROUND_COLOR);
	list.setForeground(FOREGROUND_COLOR);

	// Set font
	list.setFont(new Font("Monospaced", Font.PLAIN, 13));

	// Set the height of each row in pixels
	list.setFixedCellHeight(26);

	// Set the color of the selected item
	list.setSelectionBackground(SELECTION);
	list.setSelectionForeground(Color.WHITE);

	// Add some padding around the list items (top, left, bottom, right)
	list.setBorder(new EmptyBorder(4, 8, 4, 8));

	return list;
    }

    /**
     * Wraps a list in a styled scroll pane.
     *
     * @param list the list to wrap
     * @return a scroll pane containing the list
     */
    private JScrollPane scrollFor(final JList<String> list) {
	// Wrap the list in a scroll pane.
	JScrollPane scroll = new JScrollPane(list);

	// Set the background color of the scroll pane.
	scroll.setBackground(LIST_BACKGROUND_COLOR);

	// Add a border around the scroll pane.
	scroll.setBorder(BorderFactory.createLineBorder(new Color(50, 50, 60)));

	// Let the scroll pane grow as wide as possible but limit the height to 220 pixels
	int maxWidth = Integer.MAX_VALUE;
	int maxHeight = 220;
	scroll.setMaximumSize(new Dimension(maxWidth, maxHeight));

	// Also set the background of the inner visible area
	scroll.getViewport().setBackground(LIST_BACKGROUND_COLOR);

	return scroll;
    }

    /**
     * Creates a section label used above a formation list.
     *
     * @param text the label text
     * @return a styled label
     */
    private JLabel sectionLabel(final String text) {
	// Create a label with the given text
	JLabel label = new JLabel(text);

	// Set the text color to a gray-blueish
	label.setForeground(new Color(140, 140, 160));

	// Set the font
	label.setFont(new Font("Arial", Font.BOLD, 10));

	// Align the label to the left side
	label.setAlignmentX(LEFT_ALIGNMENT);

	return label;
    }

    /**
     * Selects the given value in the list if it exists.
     *
     * @param list the list to update
     * @param value the value to select
     */
    private static void selectInList(final JList<String> list, final String value) {
	// Get the data model of the list so we can loop through its items
	ListModel<String> model = list.getModel();

	// Loop through each item in the list
	for (int i = 0; i < model.getSize(); i++) {

	    // Check if the current item matches the value we are looking for
	    if (model.getElementAt(i).equals(value)) {

		// Select the item and scroll to it so it's visible
		list.setSelectedIndex(i);
		list.ensureIndexIsVisible(i);
		return;
	    }
	}
	// If no match was found, the selection stays unchanged
    }

}
