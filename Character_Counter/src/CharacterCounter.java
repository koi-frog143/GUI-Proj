import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * A Java Swing GUI application that counts the occurrences of a specified
 * character within a text area.
 */
public class CharacterCounter extends JFrame {

    // --- Component Declarations ---
    // These are named according to the requirements image.

    /**
     * Text area for user to input the main string.
     */
    private JTextArea messageTextArea;

    /**
     * Text field for user to input the single character to count.
     */
    private JTextField characterTextField;

    /**
     * Button to trigger the counting process.
     */
    private JButton countButton;

    /**
     * Label to display the final count.
     */
    private JLabel countLabel;

    // --- Constructor ---
    public CharacterCounter() {
        // 1. Setup the main window (JFrame)
        setTitle("Character Counter");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // Set a reasonable default size
        setSize(450, 300);
        // Use BorderLayout for the main window
        setLayout(new BorderLayout(10, 10));
        // Center the window on screen
        setLocationRelativeTo(null);

        // 2. Initialize Components

        // TextArea (with ScrollPane)
        messageTextArea = new JTextArea();
        messageTextArea.setName("messageTextArea");
        messageTextArea.setLineWrap(true);      // Good practice
        messageTextArea.setWrapStyleWord(true); // Good practice
        // Add the text area to a scroll pane for scrolling
        JScrollPane scrollPane = new JScrollPane(messageTextArea);

        // TextField (sized for a few characters)
        characterTextField = new JTextField(2); // Set columns to 2
        characterTextField.setName("characterTextField");

        // Button
        countButton = new JButton("Count");
        countButton.setName("countButton");

        // Label for result
        countLabel = new JLabel("0"); // Start with a default value
        countLabel.setName("countLabel");

        // 3. Create the Layout

        // We'll place the text area in the CENTER.
        add(scrollPane, BorderLayout.CENTER);

        // We'll create a panel for all the controls at the bottom (SOUTH).
        JPanel southPanel = new JPanel(new BorderLayout(5, 5));

        // Create a 'form' panel for the labels and fields on the left
        JPanel formPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        formPanel.add(new JLabel("Enter character:"));
        formPanel.add(characterTextField);
        formPanel.add(new JLabel("Count:"));
        formPanel.add(countLabel);

        // Add the form panel to the left/center of the south panel
        southPanel.add(formPanel, BorderLayout.CENTER);

        // Add the button to the right/east of the south panel
        // We add it to a new panel to prevent it from stretching vertically.
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(countButton);
        southPanel.add(buttonPanel, BorderLayout.EAST);


        // Add the main south panel to the frame
        add(southPanel, BorderLayout.SOUTH);

        // 4. Add Functionality (Event Handling)
        countButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                countCharacters();
            }
        });
    }

    /**
     * Core logic to count character occurrences.
     * This method is called when the 'countButton' is clicked.
     */
    private void countCharacters() {
        // Get the full string from the text area
        String text = messageTextArea.getText();

        // Get the character string from the text field
        String charText = characterTextField.getText();

        // --- Validation ---
        // If either field is empty, there's nothing to count.
        if (text.isEmpty() || charText.isEmpty()) {
            countLabel.setText("0");
            return;
        }

        // Get the *first* character from the character text field
        char charToFind = charText.charAt(0);

        // --- Counting Logic ---
        int count = 0;
        // Loop through every character in the main text
        for (int i = 0; i < text.length(); i++) {
            // If the character at the current position matches...
            if (text.charAt(i) == charToFind) {
                // ...increment the counter.
                count++;
            }
        }

        // --- Display Result ---
        // Convert the integer count to a String and set it on the label.
        countLabel.setText(String.valueOf(count));
    }

    // --- Main Method ---
    /**
     * Main entry point for the application.
     * Creates and shows the CharacterCounter GUI.
     */
    public static void main(String[] args) {
        // Ensure GUI updates are done on the Event Dispatch Thread (EDT)
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new CharacterCounter().setVisible(true);
            }
        });
    }
}