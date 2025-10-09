package com.game.src.Main;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;
public class Menu {
	public Rectangle startButton = new Rectangle(spacegame.WIDTH/2+120, 150, 100, 50);
	
public void render(Graphics g) {
	// This method will handle rendering the menu
	// You can add code here to draw the menu items, background, etc.
	Graphics2D g2d=(Graphics2D) g;
	Font font0 = new Font("Arial", Font.BOLD, 50);
	g.setFont(font0);
	g.setColor(Color.WHITE);
	g.drawString( "Space Game", spacegame.WIDTH/2, 100);
	Font font1= new Font("Arial", Font.BOLD,30);
	g.setFont(font1);
	g2d.drawString("Start", startButton.x + 15, startButton.y + 35);
	g2d.draw(startButton);
	
}
}
