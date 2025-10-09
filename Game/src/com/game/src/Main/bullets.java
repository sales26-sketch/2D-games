package com.game.src.Main;

import java.awt.Graphics;
import java.awt.image.BufferedImage;


public class bullets {
	
    private  double vely=10;
    private double x;
    private double y;
  public bullets(double x ,double y,player p) {
	// TODO Auto-generated constructor stub
	  BufferedImage rocket=spacegame.getRocket();
	  this.x=x;
	  this.y=y;
} 
  public void tick()
  {
	
	  y-=vely; // Move the bullet upwards by its velocity
     if (y==0) {
    	 spacegame.explosions.add(new Explosion(x, y, 0, 30)); // Create an explosion at the bullet's position
		
     }
  }
    public void render(Graphics g) {
    	
		 
			g.drawImage(spacegame.getRocket(),(int) x,(int) y, null); // Draw the rocket at its current position

    }
    public void setVely(double vely) {
		this.vely = vely; // Set the new velocity in the y direction
	}
    public void setx(double X) {
		this.x = X; // Set the new x position of the player
	}

	public void sety(double Y) {
		this.y = Y; // Set the new y position of the player
	}	
	public double getx() {
		return x; // Get the current x position of the player
	}
	public double gety() {
		return y; // Get the current y position of the player
	}
    
}
