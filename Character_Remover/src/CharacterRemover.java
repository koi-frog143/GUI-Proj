import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

/**
 * A Java AWT application that removes characters from a label based on
 * selected checkboxes.
 */
public class CharacterRemover extends Frame {

    // --- Constants ---
    private static final String ORIGINAL_TEXT = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private static final String VOWELS = "AEIOU";
    private static final String NUMBERS = "0123456789";

    // --- AWT Components ---
    private Label textLabel;
    private Checkbox vowelCheckbox;
    private Checkbox consonantCheckbox;
    private Checkbox numberCheckbox;
    private Button removeButton;
    private Button restoreButton;

    /**
     * Constructor to set up the GUI.
     */
    public CharacterRemover() {
        // 1. Set up the main window (Frame)
        super("Character Remover"); // Sets the title
        setLayout(new BorderLayout(10, 10)); // Use BorderLayout for overall structure

        textLabel = new Label(ORIGINAL_TEXT, Label.CENTER);
        vowelCheckbox = new Checkbox("Vowels");
        consonantCheckbox = new Checkbox("Consonants");
        numberCheckbox = new Checkbox("Numbers");
        removeButton = new Button("Remove");
        restoreButton = new Button("Restore");

        textLabel.setName("textLabel");
        vowelCheckbox.setName("vowelCheckbox");
        consonantCheckbox.setName("consonantCheckbox");
        numberCheckbox.setName("numberCheckbox");
        removeButton.setName("removeButton");
        restoreButton.setName("restoreButton");

        // 4. Set up layout
        // Add the label to the top (North)
        add(textLabel, BorderLayout.NORTH);

        // Create a panel for the checkboxes in the center
        Panel checkboxPanel = new Panel();
        checkboxPanel.setLayout(new FlowLayout());
        checkboxPanel.add(vowelCheckbox);
        checkboxPanel.add(consonantCheckbox);
        checkboxPanel.add(numberCheckbox);
        add(checkboxPanel, BorderLayout.CENTER);

        // Create a panel for the buttons at the bottom
        Panel buttonPanel = new Panel();
        buttonPanel.setLayout(new FlowLayout());
        buttonPanel.add(removeButton);
        buttonPanel.add(restoreButton);
        add(buttonPanel, BorderLayout.SOUTH);

        // 5. Add Event Listeners

        // Add listener for the 'Remove' button
        removeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                removeCharacters();
            }
        });

        // Add listener for the 'Restore' button
        restoreButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                restoreText();
            }
        });

        // Add a window listener to handle closing the application
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                System.exit(0); // Terminate the application
            }
        });

        // 6. Finalize window settings
        pack(); // Sizes the window to fit its components
        setLocationRelativeTo(null); // Centers the window on the screen
        setResizable(false);
    }

    /**
     * Core logic for the 'Remove' button.
     * It filters the ORIGINAL_TEXT based on the checkboxes and updates the label.
     */
    private void removeCharacters() {
        boolean removeVowels = vowelCheckbox.getState();
        boolean removeConsonants = consonantCheckbox.getState();
        boolean removeNumbers = numberCheckbox.getState();

        // Use StringBuilder for efficient string building
        StringBuilder filteredText = new StringBuilder();

        // Iterate over each character in the original string
        for (char c : ORIGINAL_TEXT.toCharArray()) {
            boolean keepChar = true;

            // Check if the character is a vowel
            if (removeVowels && VOWELS.indexOf(c) != -1) {
                keepChar = false;
            }

            // Check if the character is a number
            if (removeNumbers && NUMBERS.indexOf(c) != -1) {
                keepChar = false;
            }

            // Check if the character is a consonant
            // (A letter that is NOT a vowel)
            if (removeConsonants && Character.isLetter(c) && VOWELS.indexOf(c) == -1) {
                keepChar = false;
            }

            // If the character wasn't flagged for removal, add it to the result
            if (keepChar) {
                filteredText.append(c);
            }
        }

        // Update the label with the final filtered text
        textLabel.setText(filteredText.toString());
    }

    private void restoreText() {
        textLabel.setText(ORIGINAL_TEXT);
        vowelCheckbox.setState(false);
        consonantCheckbox.setState(false);
        numberCheckbox.setState(false);
    }
}