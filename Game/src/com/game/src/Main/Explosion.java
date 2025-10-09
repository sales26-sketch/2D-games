package com.game.src.Main;

import java.awt.Color;
import java.awt.Graphics;

public class Explosion {
 private double x; // X position of the explosion
 private double y; // Y position of the explosion
 private int r;
 private int maxR;
 public Explosion(double x, double y, int r, int maxR) {
  this.x = x; // Initialize the X position of the explosion
  this.y = y; // Initialize the Y position of the explosion
  this.r = r; // Initial radius of the explosion
  this.maxR = maxR; // Maximum radius of the explosion
 }
 public boolean tick() {
	 r++; // Increment the radius of the explosion
	 if (r > maxR) {
		 return true; // If the radius exceeds the maximum, return false to indicate the explosion is done
	 }
	 return false; // Otherwise, return true to indicate the explosion is still active
 }
 public void render(Graphics g) {
	 g.setColor(new Color(255, 0, 144, 255)); // Set the color for the explosion (semi-transparent white)
	 g.drawOval((int) (x - r), (int) (y - r), r * 2, r * 2); // Draw the explosion as a circle
 }
}
