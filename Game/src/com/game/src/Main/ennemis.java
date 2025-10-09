package com.game.src.Main;

import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.util.LinkedList;
import java.util.Random;
public class ennemis {
private double x ;
private double y;
spacegame game;
BufferedImage alien;
Random r = new Random(); // Random number generator
int speed = (r.nextInt(3)+1); // Speed at which the enemy moves downwards

public ennemis(double x ,double y,spacegame game){
	this.x=x;
	this.y=y;
	this.game=game;
	BufferedImage alien = spacegame.getAlien(); // Load the enemy image
	
}
public void tick()
{
	y+=speed; // Move the enemy downwards by 5 pixels each 
	
			
	if (spacegame.HEIGHT*spacegame.SCALE < y) {
		// If the enemy goes off the bottom of the screen
		speed = (r.nextInt(3)+3); // Randomly change the speed of the enemy
		y=-10;
		x = r.nextInt(640) ;// Randomly reposition the enemy
	}
}
public void render(Graphics g )
{
	g.drawImage(spacegame.getAlien(),(int) x,(int) y, null); // Draw the rocket at its current position
}

public  double getX() {
	return x; // Get the current x position of the player
}
public  double getY() {
	return y; // Get the current x position of the player
}
}