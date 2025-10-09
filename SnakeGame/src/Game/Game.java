package Game;

import java.awt.Canvas;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.awt.image.BufferStrategy;
import java.awt.image.BufferedImage;

import javax.swing.JFrame;









public class Game extends Canvas implements Runnable {
    // === Game Window Settings ===
    public static final int WIDTH = 300;
    public static final int HEIGHT = 300;
    public static final int SCALE = 2;
    public static final int GAME_UNITS= 25; 
    public final static String TITLE = "Snake Game";
    boolean updown,rightleft,up ,down ,right,left;
	private BufferedImage image = new BufferedImage(WIDTH,HEIGHT,BufferedImage.TYPE_INT_RGB); // Image to hold the game graphics    //init()
	EndGame end;

	 public static Controller P;
  public static   Apple NewApple;
  enum STATE {
		MENU,GAME,END
		
	}
	
	static STATE state = STATE.MENU; // Current game state, can be MENU or GAME
    public void init() {
        addKeyListener(new KeyInput(this)); // Add a key listener to handle keyboard input
   	P=new Controller();
        NewApple=new Apple();
        for(int i=0;i<10;i++) {
        	P.add(Controller.b);
        	
		}
        
    }
    //thread
    private boolean running = false;
    private Thread thread; // Thread to run the game loop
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
    	requestFocus();
    	// Game loop logic will go hereCL
    			init(); // Initialize game resources before starting the loop
    	long lastTime = System.nanoTime(); // Get the current time in nanoseconds
    			final double PerTick = 30.0; // Target 25 ticks per second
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
    private void tick()
    {
    	P.tick();
    	NewApple.tick();
    	
    }
    private void render() {
    	// Render game graphics logic will go here
    			// For example, draw the player, enemies, background, etc
    	  
    	    	BufferStrategy bs = this.getBufferStrategy(); // Get the buffer strategy for double buffering //this refers to canvas
    	    	if(bs== null) {
    				this.createBufferStrategy(3); // Create a buffer strategy with 3 buffers for smoother rendering
    				return; // Exit if the buffer strategy is not created yet
    			}
    	    	Graphics g = bs.getDrawGraphics(); // Get the graphics context for drawing
    	    	//here you can draw
    	    	if (state==STATE.GAME) {
    	      	g.drawImage(image, 0, 0, getWidth(), getHeight(), this ); // Draw the game image scaled to fit the canvas
    	    	for(int i=0;i<WIDTH*SCALE/GAME_UNITS;i++) {
		    		g.drawLine(0, i*GAME_UNITS, WIDTH*SCALE, i*GAME_UNITS); // Draw vertical grid lines
		    	}
    	    			    	for(int i=0;i<HEIGHT*SCALE/GAME_UNITS;i++) {
    	    			    				    		g.drawLine(i*GAME_UNITS, 0, i*GAME_UNITS, HEIGHT*SCALE); // Draw horizontal grid lines
    	    			    	}
    	    		P.render(g);
    	    		NewApple.render(g);
    	    	}
    
    else if(state==STATE.END)
    {
    	end.render(g);
    }
    	
    	    	//
    	    	g.dispose(); // Dispose of the graphics context to free resources
    	    	bs.show(); // Show the graphics on the screen
    }
    public void keyPressed(KeyEvent e) {
   	 int key = e.getKeyCode();
  	  
if (state==STATE.GAME) {
   	  // Handle key press events
   	  // For example, move the player plane based on arrow keys or WASD keys
   	 if (!rightleft) {
   	  if (key == KeyEvent.VK_UP && !down) {
   		  
  		  P.setValY(-10);
  		P.setValX(0);
          updown=true;
         down=false;
         left=false;
    		right=false;
   	  } else if (key == KeyEvent.VK_DOWN && !up) {
   	   // Move player down
   		 // Example: Move player down by 1 pixel
   		 P.setValY(10); 
   		P.setValX(0);
   		updown=true;
   		up=false;
   		left=false;
   		right=false;

   	  }
   	  if(updown) {
   	  } else if (key == KeyEvent.VK_LEFT && !right) {
   	   // Move player left
   		 P.setValX(-10);  
   		P.setValY(0);
          rightleft=true;
   		right=false;
   		up=false;
  		 down=false;
   	  } else if (key == KeyEvent.VK_RIGHT && !left) {
   	   // Move player right
   		// Example: Move player right by 1 pixel
   		 P.setValX(10);
   		P.setValY(0);
   		 rightleft=true;
   		 left=false;
   		 up=false;
   		 down=false;
   	  }
   	 }
}
    }
   	public void keyReleased(KeyEvent e) {
  	  // Handle key release events
  	  // For example, stop moving the player plane when the key is released
  		  int key = e.getKeyCode();
      	  
      	  if (key == KeyEvent.VK_UP) {
      	   // Move player up
      		  P.setValX(0);
      		  updown=false;
      		  up=true;
      	  } else if (key == KeyEvent.VK_DOWN) {
      	   // Move player down
      		  P.setValX(0);
      		updown=false;
      		down=true;
      	  } else if (key == KeyEvent.VK_LEFT) {
      	   // Move player left
      		  P.setValY(0);
      		  rightleft=false;
      		  left =true;
// Example: Move player left by 1 pixel
      	  } else if (key == KeyEvent.VK_RIGHT) {
      	   // Move player right
      		  P.setValY(0);
      		  rightleft=false;
      		  right=true;

 // Example: Stop moving player when key is released
      				
  	 }
  	 
   	  }
		  
   		
   
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 // Set canvas dimensions
		Game game=new Game();
        game.setPreferredSize(new Dimension(WIDTH * SCALE, HEIGHT * SCALE));//
        game.setMaximumSize(new Dimension(WIDTH * SCALE, HEIGHT * SCALE));
        game.setMinimumSize(new Dimension(WIDTH * SCALE, HEIGHT * SCALE));

        // Create and configure the window
        JFrame frame = new JFrame(Game.TITLE);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.add(game);
        frame.pack(); // Resize window to fit game
        frame.setLocationRelativeTo(null); // Center the window on screen
        frame.setVisible(true);

        // Start the game loop
        game.start();
	}



}
