package Game;

import java.awt.Color;
import java.awt.Graphics;

public class Player {
    int x, y; // position
    static final int SIZE = 25; // segment size

    public Player(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void render(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(x, y, SIZE, SIZE);
    }
}
