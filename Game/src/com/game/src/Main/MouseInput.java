package com.game.src.Main;

import java.awt.Rectangle;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class MouseInput  implements MouseListener{

	@Override
	public void mouseClicked(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mousePressed(MouseEvent e) {
		// TODO Auto-generated method stub
		//public Rectangle startButton = new Rectangle(spacegame.WIDTH/2+120, 150, 100, 50);
		int mx = e.getX();
		int my = e.getY();	
		if (mx >= spacegame.WIDTH/2+120 && mx <= spacegame.WIDTH/2+220 && my >= 150 && my <= 200) {
			// If the mouse is clicked within the start button's rectangle
			spacegame.state = spacegame.STATE.GAME; // Change the game state to GAME
		}
	}

	@Override
	public void mouseReleased(MouseEvent e) {
		// TODO Auto-generated method stub
	
		

	}

	@Override
	public void mouseEntered(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseExited(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}
 
}
