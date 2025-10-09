package Game;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;

import java.util.Random;

public class Apple {
	static Random r = new Random();
	int  headX,headY;
	int score=0;
	int range=25;


private static int AppleX=r.nextInt(((int)Game.WIDTH*Game.SCALE/Game.GAME_UNITS))*Game.GAME_UNITS;
private static int AppleY=r.nextInt(((int)Game.HEIGHT*Game.SCALE/Game.GAME_UNITS))*Game.GAME_UNITS;


public void tick()
{
	
	  
		  if (Math.abs( AppleX- Controller.head.x) < range && Math.abs(AppleY - Controller.head.y) < range)
		  {
			  score++;
			  System.out.println("collision");
			   AppleX=r.nextInt(((int)Game.WIDTH*Game.SCALE/Game.GAME_UNITS))*Game.GAME_UNITS;
			   AppleY=r.nextInt(((int)Game.HEIGHT*Game.SCALE/Game.GAME_UNITS))*Game.GAME_UNITS;
			   for(int i=0;i<10;i++) {
		        	Game.P.add(Controller.b);
		        	
				}
		  }
}
public void render (Graphics g)
{
	
	
	g.setColor(Color.RED);
	g.fillOval(AppleX, AppleY, 25, 25);



}

}
