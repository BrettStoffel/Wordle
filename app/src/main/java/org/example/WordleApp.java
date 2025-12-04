/*
  * The purpose of this class is to create the GUI for the Wordle game application.
  * It provides a grid for displaying guesses, input field for user guesses.
  * It also provides buttons to start a new game and submit guesses.
  * It interacts with the Wordle game logic to process guesses and update the UI accordingly.
  * It also establishes when the game should start and end with win/loss conditions.
  * The grid, current row, and guess input are reset when a new game starts.
*/

package org.example;

import javax.swing.*;
import java.awt.*; 

public class WordleApp extends JFrame {
    // GUI Components
    private JPanel topPanel;
    private JButton startButton;
    
    // Game grid panel
    private JPanel gridPanel;

    // Input panel
    private JPanel bottomPanel;
    private JTextField guessField;
    private JButton submitButton;
 
    // Grid labels for each cell in the game grid
    private JLabel[][] gridLabels = new JLabel[6][5]; // hold labels for each cell in grid
    private int currentRow = 0; // Track current attempt row (0-5)

     // Your Wordle game logic class instance
    private Wordle game;

    public WordleApp() {
        setTitle("Wordle Game");
        setSize(400, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Top panel with start button
        topPanel = new JPanel(new FlowLayout());
        startButton = new JButton("Start New Game");
        topPanel.add(startButton);
        add(topPanel, BorderLayout.NORTH);


        // Make the grid panel but keep it hidden initially
        gridPanel = new JPanel();
        gridPanel.setLayout(new GridLayout(6,5));
            for (int row = 0; row < 6; row++) { 
                for (int col = 0; col < 5; col++) {
                    JLabel cell = new JLabel("", SwingConstants.CENTER);
                    cell.setOpaque(true); // Allow background color to change
                    cell.setBackground(Color.WHITE);
                    cell.setBorder(BorderFactory.createLineBorder(Color.BLACK)); // Add border for visibility
                    gridLabels[row][col] = cell; // Store reference for later updates
                    gridPanel.add(cell);
                }
            }

        add(gridPanel, BorderLayout.CENTER);

        gridPanel.setVisible(false); // Hide game panel initially
        
        
        // Make the bottom panel with input field and submit button inside
        bottomPanel = new JPanel(new FlowLayout());
        guessField = new JTextField();
        guessField.setPreferredSize(new Dimension(100, 25));

        submitButton = new JButton("Submit Guess");

        bottomPanel.add(guessField);
        bottomPanel.add(submitButton);

        add(bottomPanel, BorderLayout.SOUTH);

        bottomPanel.setVisible(false); // Hide input panel initially
        submitButton.setEnabled(false); // Disable submit until game starts


        // Start button (pressed) action to show the game panel (grid)
        startButton.addActionListener(e -> {
            gridPanel.setVisible(true); // Show game panel when start is clicked
            bottomPanel.setVisible(true); // Show input panel when start is clicked
            startButton.setEnabled(false); // Disable start button after starting

            game = new Wordle(); // Initialize your Wordle game logic, Instantiate new game - Composition with Wordle class
            currentRow = 0; // Reset current row for the new game

            setUpNewGrid(); // Clear and set up the grid for a new game
            guessField.setText(""); // Clear input field

            submitButton.setEnabled(true); // Enable submit button
        });


        // Submit button (pressed) places guess in the grid
        submitButton.addActionListener(e -> {
            String guess = guessField.getText().trim().toLowerCase(); // Get user input, and normalize to lowercase
            // Ensure game has started OPTIONAL
            if (game == null) {
                JOptionPane.showMessageDialog(this, "Start the game first!");
                return;
            }

            // Validate input length
            if (guess.length() != 5) {
                JOptionPane.showMessageDialog(this, "Guess must be 5 letters.");
                return;
            }

            // Can only submit if there are remaining attempts
            if (currentRow >= 6) {
                JOptionPane.showMessageDialog(this, "No more attempts left!");
                return;
            }

            String result = game.makeGuess(guess); // Process the guess through your Wordle logic


            // Place letters in the current row of the grid
            for (int col = 0; col < 5; col++) {
                gridLabels[currentRow][col].setText(String.valueOf(guess.charAt(col)));

                // Color the cell based on result
                switch (result.charAt(col)) {
                    case 'G':
                        gridLabels[currentRow][col].setBackground(Color.GREEN);
                        break;
                    case 'Y':
                        gridLabels[currentRow][col].setBackground(Color.YELLOW);
                        break;
                    case 'N':
                        gridLabels[currentRow][col].setBackground(Color.LIGHT_GRAY);
                        break;  
                }
            }

            // Check for win/loss
            if (game.getAttempts() >= 6 || result.equals("GGGGG")) { // Game over conditions
                if (result.equals("GGGGG")) {
                    JOptionPane.showMessageDialog(this, "You Won!");
                } else {
                    JOptionPane.showMessageDialog(this, "You Lost! The word was " + game.getSecretWord());
                }
                submitButton.setEnabled(false); // Disable further submissions
                startButton.setEnabled(true); // Re-enable start button for new game
            } else {
            // If game continues, move to next row and reset input
            currentRow++; // Move to next row for next guess
            guessField.setText(""); // Clear input field
            }
        });

        setVisible(true);
    }

    // Clears and sets up the grid for a new game
    private void setUpNewGrid() {
        for (int row = 0; row < 6; row++) {
            for (int col = 0; col < 5; col++) {
                gridLabels[row][col].setText("");
                gridLabels[row][col].setBackground(Color.WHITE);
            }
        }
    }
}
