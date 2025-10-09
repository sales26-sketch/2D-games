package com.game.src.Main;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.util.LinkedList;

import com.game.src.Main.spacegame.STATE;



public class EndGame {
	public Rectangle ENDS = new Rectangle(spacegame.WIDTH/2+90, 150,220, 50);
	player p;
	LinkedList<ennemis> E;
	STATE state;
	spacegame Spacegame;
	int range=20;
	public EndGame(spacegame Spacegame,player p,LinkedList<ennemis> E)
	{
		this.p=p;
		this.E=E;
		this.Spacegame=Spacegame;
	}
	public void tick()
	{
		for (int i =0;i<E.size();i++) {
		   	if ((Math.abs(p.getX() - Conroller.E.get(i).getX()) < range && Math.abs(p.getY() - Conroller.E.get(i).getY()) < range))
	{
		   		spacegame.state = spacegame.STATE.END;
	}
 }
	}
	public void render(Graphics g) {
    
   	{
   	// This method will handle rendering the end game screen
   			// You can add code here to draw the end game items, background, etc.
   			// For example, you might want to display a message or a button to restart the game
   			Graphics2D g2d=  (Graphics2D) g;
   			Font font0 = new Font("Pricedown", Font.BOLD, 50);
   			g.setFont(font0);
   			g.setColor(new Color(255,0,50)); // Set color to red
   			g2d.drawString("WASTED",ENDS.x+15, ENDS.y+35);
   			g2d.draw(ENDS);
   	}

		
        
		
	}
}
