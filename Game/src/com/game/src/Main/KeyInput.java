package com.game.src.Main;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class KeyInput extends KeyAdapter {
	 // This class handles keyboard input for the game
	spacegame game; // Reference to the main game class
	public KeyInput(spacegame game) {
  // Constructor to initialize key input handling
  // For example, add this KeyInput instance to the game window or canvas
		this.game=game;
 }
 public void keyPressed(KeyEvent e) {
  game.keyPressed(e); // Call the keyPressed method in the main game class
 }
 public void keyReleased(KeyEvent e) {
  // Handle key release event
	   game.keyReleased(e); // Call the keyReleased method in the main game class
 }
}
