package com.game.src.Main;

import java.awt.image.BufferedImage;
// This class is used to load images from the resources folder
public class BufferedImages {
  private  BufferedImage image;
  public BufferedImage loadImage(String path) {
	try {
	  image = javax.imageio.ImageIO.read(getClass().getResource(path));
	} catch (Exception e) {
	  e.printStackTrace();
	}
	return image;
  }
}
