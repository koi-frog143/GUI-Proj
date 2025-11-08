import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * A Java Swing GUI application that counts the occurrences of a specified
 * character within a text area.
 * This version is designed to work with the IntelliJ GUI Form Designer.
 */
public class Character_Counter extends JFrame { // <-- FIX 1: Add "extends JFrame"

    // --- Component Declarations ---
    // These will be "bound" to the components you create in the .form file.
    private JTextArea messageTextArea;
    private JTextField characterTextField;
    private JButton countButton;
    private JLabel countLabel;
    private JPanel mainPanel; // The root panel you design in the .form file

    // --- Constructor ---
    public Character_Counter() {
        // 1. Setup the main window (JFrame)
        setTitle("Character Counter");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(450, 300);
        setLocationRelativeTo(null);

        // 2. THIS IS THE MAGIC LINE
        // It tells the JFrame to use the panel you designed in the .form file.
        setContentPane(mainPanel);

        // 3. Keep your event handler
        // The designer builds the button, but you still need
        // to tell the button what to do in your Java code.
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
    // <-- FIX 2: Add the main method back in
    /**
     * Main entry point for the application.
     * Creates and shows the CharacterCounter GUI.
     */
    public static void main(String[] args) {
        // Ensure GUI updates are done on the Event Dispatch Thread (EDT)
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                // This line creates your frame and makes it visible
                Character_Counter frame = new Character_Counter();
                frame.setVisible(true);
            }
        });
    }
}