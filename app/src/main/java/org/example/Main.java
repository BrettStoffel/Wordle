/*
  * The purpose of this class is to create the main method that launches the Wordle application.
*/

package org.example;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(WordleApp::new); // Launch the Wordle application
    }
}
