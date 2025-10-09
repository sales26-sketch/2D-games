package com.game.src.Main;

import java.awt.Graphics;
import java.util.LinkedList;

public class Conroller {
	private LinkedList<bullets> b = new LinkedList<bullets>();
bullets tempbullet;
spacegame game;
public static LinkedList<ennemis> E;

public Conroller(spacegame game,LinkedList<ennemis> E)
{
	this.game=game;
	Conroller.E=E;
}
public void tick() {
    for (int i = 0; i < b.size(); i++) {
        tempbullet = b.get(i);
        
        for  (int j = E.size()-1; j >= 0; j--)
        {
        	double bulletX = tempbullet.getx();
        	double bulletY = tempbullet.gety();
        	double enemyX = E.get(j).getX();
        	double enemyY = E.get(j).getY();
        	int range =20;
        
         if( (Math.abs(bulletX - enemyX) < range && Math.abs(bulletY - enemyY) < range))
         {
        	 System.out.println("ennemy down");
        	 spacegame.ennemy_killed=(spacegame.ennemy_killed+ 1); // Increment the enemy killed count
        	 if(!(E.isEmpty()))
        	 {
        	 E.remove(j);
        	 } 
        	 j--; // Decrement j to account for the removed enemy
        	 spacegame.explosions.add(new Explosion(bulletX, bulletY, 0, 30)); // Create an explosion at the bullet's position
        	 b.remove(i); // Remove the bullet that hit the enemy
         }
        }
        tempbullet.tick(); // Updates bullet position
    }
}
public void render(Graphics g) {
    for (int i = 0; i < b.size(); i++) {
        tempbullet = b.get(i);
        tempbullet.render(g); // Draws each bullet on screen
    }
}
public void addBullet(bullets block) {
    b.add(block);
}
public void removeBullet(bullets block) {
    b.remove(block);
}


}
