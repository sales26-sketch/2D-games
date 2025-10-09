package Game;

import java.awt.Graphics;
import java.util.LinkedList;


public class Controller {
	int ValX=10;
	int ValY;
 	public static LinkedList<Player> b = new LinkedList<Player>();
	
	private Player temp; 
	public static Player head = new Player (150,150);
	
	
	
	public Controller() {
		
		b.add(head)	;
	
}
	
	
	public void tick() {
	    // Store previous positions of all parts
	    int[] prevX = new int[b.size()];
	    int[] prevY = new int[b.size()];

	    for (int i = 0; i < b.size(); i++) {
	        prevX[i] = b.get(i).x;
	        prevY[i] = b.get(i).y;
	    }

	    // Move head
	    Player head = b.getFirst();
	    head.x += ValX;
	    head.y += ValY;

	    // Move body using stored positions
	    for (int j = 1; j < b.size(); j++) {
	        b.get(j).x = prevX[j - 1];
	        b.get(j).y = prevY[j - 1];
	    }

	    // Border checks
	    if (head.x > Game.WIDTH * Game.SCALE - Game.GAME_UNITS) {
	        head.x = Game.WIDTH * Game.SCALE - Game.GAME_UNITS;
	    }
	    if (head.x < 0) {
	        head.x = 0;
	    }
	    if (head.y > Game.HEIGHT * Game.SCALE - Game.GAME_UNITS) {
	        head.y = Game.HEIGHT * Game.SCALE - Game.GAME_UNITS;
	    }
	    if (head.y < 0) {
	        head.y = 0;
	    }
for (int j =b.size()-1 ; j>1; j--)
{
	if (b.get(0).x==b.get(j).x && b.get(0).y==b.get(j).y) {
		System.out.println("game over");
	}
}  
	}

	
	public void render(Graphics g)
	{
		for (int i = 0; i < b.size(); i++) {
	        temp = b.get(i);
	        temp.render(g); 
	    }
	}
	//
	
public void add(LinkedList<Player> b)
{
	Player tail = b.getLast();
    Player e = new Player(tail.x-25, tail.y-25);
    b.add(e);

}


public int getValX() {
	return ValX;
}
public void setValX(int valX) {
	ValX = valX;
}
public int getValY() {
	return ValY;
}
public void setValY(int valY) {
	ValY = valY;
}
}
