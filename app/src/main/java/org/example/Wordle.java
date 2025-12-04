/*
  * The purpose of this class is to implement the core logic of the Wordle game.
  * It loads the valid words from a text file into a list.
  * It selects a random secret word from that list.
  * It processes user guesses and provides feedback on letter correctness and positioning as a string.
*/

package org.example;

import java.io.*;
import java.util.*;

public class Wordle {
    // Game attributes
    private int attempts;
    private String secretWord;
    private List<String> wordList;

    // Constructor to initialize the game attributes
    public Wordle() {
        this.wordList = loadWordList();
        this.secretWord = selectSecretWord();
        this.attempts = 0;
    }

    // Returns the number of attempts made so far
    public int getAttempts() {
        return attempts;
    }

    // Loads the list of valid 5-letter words from a file
    private List<String> loadWordList() {
        List<String> words = new ArrayList<>(); // Idea: holds words from file in a list
        String FILE_NAME = "words.txt";
        File file = new File("app/src/main/resources/" + FILE_NAME);

        // Check if file exists, if not -> throw exception
        if (!file.exists()) {
            throw new IllegalStateException("Word list file not found: " + file.getAbsolutePath());
        }

        // Read words from the file, and then place in the list
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim().toLowerCase(); // Strips whitespace and converts to lowercase
                if (line.length() == 5) {   // Only add 5-letter words
                     words.add(line);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return words;
    }

    // Selects a random secret word from the word list
    private String selectSecretWord() {
        if (wordList.isEmpty()) {
            throw new IllegalStateException("The word list is empty. Cannot select a secret word.");
        }

        // Randomly select a word from the list
        Random rand = new Random();
        String answer = wordList.get(rand.nextInt(wordList.size()));
        return answer;
    }

    // Tests access to secret word and to display at the end of the game if the user loses
    public String getSecretWord() {
        return secretWord;
    }

    // Processes a user's guess and returns feedback as a string of made up of 'G', 'Y', and 'N'
    public String makeGuess(String guess) {
        guess = guess.toLowerCase(); // Normalize guess to lowercase
        if (guess.length() != 5) {
            throw new IllegalArgumentException("Guess must be a 5-letter word.");
        }
        attempts++; // Increment attempt count (new guess/attempt is made)

        // Build result string based on the guess
        StringBuilder result = new StringBuilder("NNNNN"); // N = Not in word. Also, assume all letters are incorrect initially
        boolean[] secretUsed = new boolean[5]; // To track letters that are already matched

        // Check for correct letters in correct positions
        for (int i = 0; i < 5; i++) {
            if (guess.charAt(i) == secretWord.charAt(i)) {
                result.setCharAt(i, 'G'); // G = Green (correct position)
                secretUsed[i] = true; // Mark this letter as used
            }
        }

        // Check for correct letters in wrong positions
        for (int i = 0; i < 5; i++) {
            if (result.charAt(i) == 'G') {
                continue; // Skip already matched letters
            }
            for (int j = 0; j < 5; j++) {
                // Check if letter is in secret word and not already used
                if (!secretUsed[j] && guess.charAt(i) == secretWord.charAt(j)) {
                    result.setCharAt(i, 'Y'); // Y = Yellow (wrong position)
                    secretUsed[j] = true; // Mark this letter as used
                    break;
                }
            }
        }

        return result.toString(); // Return the modified result string
    }
}
