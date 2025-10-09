package com.game.src.Main;

import java.awt.Canvas;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.awt.image.BufferStrategy;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

import javax.swing.JFrame;

public class spacegame extends Canvas implements Runnable {

    // === Game Window Settings ===
    public static final int WIDTH = 320;
    public static final int HEIGHT = WIDTH / 12 * 9;
    public static final int SCALE = 2;
    public final static String TITLE = "2D Space Game";

    // === Game Thread Management ===
    private boolean running = false;
    private Thread thread; // Thread to run the game loop
    private static BufferedImage plane; // Image for the player plane
    private static BufferedImage rocket; // Image for the rocket
    private static BufferedImage ennemi;
    private static BufferedImage alien; // Image for the alien enemy
     boolean is_shooting ; // Flag to check if the player is shooting
    private BufferedImage image = new BufferedImage(WIDTH,HEIGHT,BufferedImage.TYPE_INT_RGB); // Image to hold the game graphics
    BufferedImages loader = new BufferedImages(); // Loader to handle image loading
    
    private BufferedImage background;
    private player p;
    bullets b;
    controller CL; // Controller for managing bullets
    Conroller c;
  public static int ennemy_killed=0;
 public   int  ennemy_count=3; 
 private Menu menu;
 static EndGame end;

    

	public static ArrayList<Explosion> explosions = new ArrayList<Explosion>(); // List to hold explosions
	public static boolean exit;
	enum STATE {
		MENU,GAME,END
		
	}
	
	static STATE state = STATE.MENU; // Current game state, can be MENU or GAME
	
    public void init() {
		// Initialize game resources, load images, etc.
		// For example, load the background image or player sprite
    	requestFocus(); // Request focus for keyboard input
    	  try {
    		  rocket=loader.loadImage("/rocket.png"); // Load the rocket image from resources
        	   plane= loader.loadImage("/plane.png"); // Load the plane image from resources
        	   
        	  
        	   alien=loader.loadImage("/alien.png");
        	   background = loader.loadImage("/background.jpg");
        	  System.out.println(plane == null ? "❌ plane est null" : "✅ plane est bien chargé");// Check if the image is loaded successfully

    	} catch (Exception e) {
    		e.printStackTrace(); // Handle any exceptions that occur during image loading
        }
    	  		addKeyListener(new KeyInput(this)); // Add a key listener to handle keyboard input
    	  		addMouseListener(new MouseInput()); // Add a mouse listener to handle mouse input
 p = new player(200,200); // Create a new player instance at position (100, 100)
 c= new Conroller(this,controller.getLL());
 CL= new controller(this); // Create a new enemy instance at position (100, 100)
	CL.createEnnemy(ennemy_count); // Create new enemies
	menu = new Menu(); // Initialize the menu
    end=new EndGame(this, p,CL.E);
    
    }
  
  

    // === Start the Game Thread ===
    public synchronized void start() {
        if (running) return; // Prevent starting the game if it's already running
        running = true;
        thread = new Thread(this); // Create a new thread for the game loop
        thread.start(); // Start the thread
    }

    // === Stop the Game Thread ===
    public synchronized void stop() {
        if (!running) return; // Prevent stopping the game if it's not running
        running = false;
        try {
            thread.join(); // Wait for the thread to finish
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
      
    
        }

    // === Game Loop ===
    private int frames = 0;
    private int ticks = 0;

    public void run() {
        // Game loop logic will go hereCL
    			init(); // Initialize game resources before starting the loop
    	long lastTime = System.nanoTime(); // Get the current time in nanoseconds
    			final double PerTick = 60.0; // Target 60 ticks per second
    			double nsPerTick = 1000000000 / PerTick; // Convert to nanoseconds per tick
    					double delta = 0; // Delta time for managing game updates
    					long timer = System.currentTimeMillis();
        while (running) {
            // update();
            // render();
        	long now = System.nanoTime(); // Get the current time in nanoseconds
        				
        							delta += (now - lastTime) / nsPerTick; // Calculate the time since the last tick
        										lastTime = now; // Update lastTime to the current time
        										if (delta >= 1) { // If enough time has passed for a tick
													tick(); // Call the tick method to update game state
													delta--; // Decrease delta by 1 tick
													ticks++;
												}
        													render(); // Call the render method to draw the game graphics
        													   frames++;
															if (System.currentTimeMillis() - timer >= 1000) {
        												            timer += 1000;
        												          
																	System.out.println("FPS: " + frames + " | Ticks: " + ticks);
        												            frames = 0;
        												            ticks = 0;
        												        }
        }
        stop(); // Stop the game when the loop ends
    }
    // === Game Update Method ===
    private void tick() {
    	if (state == STATE.GAME) {
		// Update game state logic will go here
		// For example, update player position, check for collisions, etc.
    	p.tick();// Update the player state
    	c.tick();// Update the controller state
    	for (int i =0 ; i<explosions.size();i++) {
    		boolean remove = explosions.get(i).tick(); // Update each explosion and check if it should be removed
    		if(remove) {
				explosions.remove(i); // Remove the explosion if it is done
				i--; // Decrement i to account for the removed element
			}
    		
    	}

		CL.tick(); // Update the controller which manages bullets and enemies
		end.tick();
    	}
		if (ennemy_killed >= ennemy_count) {
			// If all enemies are killed, create new enemies
			ennemy_count+=2;
			ennemy_killed = 0; // Reset the enemy killed count
			CL.createEnnemy(ennemy_count); // Create new enemies
		}
		
    	
	}
    // === Game Render Method ===
    private void render() {
		// Render game graphics logic will go here
		// For example, draw the player, enemies, background, etc
  
    	BufferStrategy bs = this.getBufferStrategy(); // Get the buffer strategy for double buffering //this refers to canvas
    	if(bs== null) {
			this.createBufferStrategy(3); // Create a buffer strategy with 3 buffers for smoother rendering
			return; // Exit if the buffer strategy is not created yet
		}
    	Graphics g = bs.getDrawGraphics(); // Get the graphics context for drawing
    	////here we can draw the game graphics
    	///
    	g.drawImage(image, 0, 0, getWidth(), getHeight(), this ); // Draw the game image scaled to fit the canvas
    	g.drawImage(background,0,0,this); // Draw the background image at position (0, 0)
    	if(state == STATE.GAME) {
      	p.render(g); // Render the player on the game image
      	c.render(g);
      	CL.render(g); // Render the controller which manages bullets and enemies
      	for(int i = 0; i < explosions.size(); i++) {
      					explosions.get(i).render(g); // Render each explosion in the list
      	}
    	}else if(state == STATE.MENU) {
    		// Render the menu state graphics
    		menu.render(g); // Render the menu graphics
    		
    		}else if(state==STATE.END)
    		{
    			end.render(g);
    			
    		}

    	  /*  if (plane != null) {
    	        g.drawImage(plane, 1, 1, null);
    	    } else {
		        System.out.println("❌ plane image is null, cannot draw it.");
		    }
    	*/
    	///
    	
    	g.dispose(); // Dispose of the graphics context to free resources
    	bs.show(); // Show the graphics on the screen
	}
    public void keyPressed(KeyEvent e) {
    	 int key = e.getKeyCode();
   	  
    	if (state == STATE.GAME) {
    	  // Handle key press events
    	  // For example, move the player plane based on arrow keys or WASD keys
    	 
    	  if (key == KeyEvent.VK_UP) {
    	   // Move player up
    		  p.setVelY(-5); // Example: Move player up by 1 pixel
    	  } else if (key == KeyEvent.VK_DOWN) {
    	   // Move player down
    		  p.setVelY(5); // Example: Move player down by 1 pixel
    	  } else if (key == KeyEvent.VK_LEFT) {
    	   // Move player left
    		  p.setVelX(-5); // Example: Move player left by 1 pixel
    	  } else if (key == KeyEvent.VK_RIGHT) {
    	   // Move player right
    		  p.setVelX(5); // Example: Move player right by 1 pixel
    	  }else if (key ==KeyEvent.VK_SPACE && !is_shooting) {
    		  c.addBullet(new bullets(p.getX(),p.getY(),p));
    		  is_shooting = true; // Set the shooting flag to true when space is pressed
    	  }else if (key == KeyEvent.VK_SPACE) {
			  is_shooting = false; // Reset the shooting flag when space is released
		  }
    	else if (key==KeyEvent.VK_ESCAPE) {
			// Handle key presses in the end state
			// For example, start the game when Enter is pressed
    		state=STATE.END;
			System.out.println("Echarp");
    	}
		}
    }
    
    	 
    	 public void keyReleased(KeyEvent e) {
    	  // Handle key release events
    	  // For example, stop moving the player plane when the key is released
    		  int key = e.getKeyCode();
        	  
        	  if (key == KeyEvent.VK_UP) {
        	   // Move player up
        		  p.setVelY(0); // Example: Move player up by 1 pixel
        	  } else if (key == KeyEvent.VK_DOWN) {
        	   // Move player down
        		  p.setVelY(0); // Example: Move player down by 1 pixel
        	  } else if (key == KeyEvent.VK_LEFT) {
        	   // Move player left
        		  p.setVelX(0); // Example: Move player left by 1 pixel
        	  } else if (key == KeyEvent.VK_RIGHT) {
        	   // Move player right
        		  p.setVelX(0); // Example: Stop moving player when key is released
        				
    	 }
    	 }

    // === Entry Point (main method) ===
    public static void main(String[] args) {
        spacegame game = new spacegame();

        // Set canvas dimensions
        game.setPreferredSize(new Dimension(WIDTH * SCALE, HEIGHT * SCALE));//
        game.setMaximumSize(new Dimension(WIDTH * SCALE, HEIGHT * SCALE));
        game.setMinimumSize(new Dimension(WIDTH * SCALE, HEIGHT * SCALE));

        // Create and configure the window
        JFrame frame = new JFrame(spacegame.TITLE);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.add(game);
        frame.pack(); // Resize window to fit game
        frame.setLocationRelativeTo(null); // Center the window on screen
        frame.setVisible(true);

        // Start the game loop
        game.start();
    }
    // === Getters and Setters (if needed) ===
    public static BufferedImage getPlane() {
		return plane; // Getter for the plane image
	}
  
    	public static BufferedImage getRocket() {
    		return rocket;
    	}
   
   public static BufferedImage getAlien() {
	   		return alien; // Getter for the alien image
   }
   public int getEnnemy_killed() {
		return ennemy_killed;
	}



	public void setEnnemy_killed(int ennemy_killed) {
		this.ennemy_killed = ennemy_killed;
	}



	public   int getEnmy_count() {
		return ennemy_count;
	}



	public void setEnmy_count(int enmy_count) {
		this.ennemy_count = enmy_count;
	}
   }

