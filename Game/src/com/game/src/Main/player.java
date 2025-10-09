package com.game.src.Main;

import java.awt.Graphics;
import java.awt.image.BufferedImage;
// This class represents the player in the game

public class player {
	private double x ;
	private double y ;
	private double velX = 0; // Velocity in the x direction
	private double velY = 0; // Velocity in the y direction
//constructor	
	public player(int x, int y) {
		// Initialize player properties, such as position, health, etc.
		// For example, set the initial position of the player plane
		this.x = x;
		this.y = y;
		BufferedImage plane = spacegame.getPlane(); // 
		System.out.println("Player initialized");
	}
public void tick() {
		// Update player state, such as position, health, etc.
		// For example, move the player plane based on user input
	x += velX; // Update the x position based on velocity
	y +=velY;
	
	
	if (x< 0)
		x =-5; // Prevent the player from moving off the left edge of the screen
	if (x>640-80) 
		x = 640-80; // Prevent the player from moving off the right edge of the screen
	if (y< 0)
		y = -5; // Prevent the player from moving off the top edge of the screen
	if (y>480-80)
		y = 480-80; // Prevent the player from moving off the bottom edge of the screen
		// You can also add logic to handle player health, score, etc. here
		
	}
public void render(Graphics g) {
		// Render the player on the screen
		// For example, draw the player plane at its current position
	g.drawImage(spacegame.getPlane(),(int) x,(int) y, null); // Draw the player plane at its current position
		
	}
	
public  double getX() {
		return x; // Get the current x position of the player
	}

	public  double getY() {
		return y; // Get the current y position of the player
	}

	public void setX(double x) {
		this.x = x; // Set the new x position of the player
	}

	public void setY(double y) {
		this.y = y; // Set the new y position of the player
	}	
	public double getVelX() {
		return velX; // Get the current velocity in the x direction
	}
	public double getVelY() {
		return velY; // Get the current velocity in the y direction
	}
	public void setVelX(double velX) {
		this.velX = velX; // Set the new velocity in the x direction
	}
	public void setVelY(double velY) {
		this.velY = velY; // Set the new velocity in the y direction
	}


}
