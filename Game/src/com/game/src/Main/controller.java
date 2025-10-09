package com.game.src.Main;

import java.awt.Graphics;
import java.util.LinkedList;
import java.util.Random;

public class controller {
public static LinkedList<ennemis> E = new LinkedList<ennemis>();
ennemis Tempennemis;
spacegame game;
Random r = new Random();


public boolean  deadEnnemi;
public controller(spacegame game)
{
	this.game=game;
	
}
public void tick() {
	for(int i =0;i<E.size();i++) 
	{
		
	
	   /* deadEnnemi=false;*/
		Tempennemis=E.get(i);
		Tempennemis.tick();
	/*	if (deadEnnemi) {
			E.remove(E.get(i));
	     }*/
}
}
public void render(Graphics g) {
	for(int i =0;i<E.size();i++) {
		Tempennemis=E.get(i);
		Tempennemis.render(g);
	}
}
public  void createEnnemy(int ennemyCount)
{
	for(int i=0;  i<ennemyCount;i++) {
		
		E.add(new ennemis(r.nextInt(620)-20, -10, game)); // Initialize enemies at the start
}
	
	
}
public static LinkedList<ennemis> getLL()
{
	return E;
}
}
