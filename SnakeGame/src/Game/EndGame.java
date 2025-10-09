package Game;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.util.LinkedList;





public class EndGame {
	
	
	int range=20;
	
	public void render(Graphics g) {
    
   	{
   	// This method will handle rendering the end game screen
   			// You can add code here to draw the end game items, background, etc.
   			// For example, you might want to display a message or a button to restart the game
   			Graphics2D g2d=  (Graphics2D) g;
   			Font font0 = new Font("Pricedown", Font.BOLD, 50);
   			g.setFont(font0);
   			g.setColor(new Color(255,0,50)); // Set color to red
   			g2d.drawString("WASTED",Game.WIDTH, Game.HEIGHT/2);
   			
   	}

		
        
		
	}
}
