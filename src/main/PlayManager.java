package main;

import tetromino.Block;
import tetromino.Tetromino;
import tetromino.Tetromino_L1;

import java.awt.*;

public class PlayManager {

    final int WIDHT = 360;
    final int HEIGHT = 600;
    public static int left_x;
    public static int right_x;
    public static int top_y;
    public static int bottom_y;

    Tetromino currentTetromino;
    final int TETROMINO_START_X;
    final int TETROMINO_START_Y;

    public PlayManager() {

        left_x = (GamePanel.WIDTH/2) - (WIDHT/2);
        right_x = left_x + WIDHT;
        top_y = 50;
        bottom_y = top_y + HEIGHT;

        TETROMINO_START_X = left_x + (WIDHT/2) - Block.SIZE;
        TETROMINO_START_Y = top_y + Block.SIZE;

        currentTetromino = new Tetromino_L1();
        currentTetromino.setXY(TETROMINO_START_X, TETROMINO_START_Y);

    }

    public void update() {


    }

    public void draw(Graphics2D graphics2D) {

        graphics2D.setColor(Color.white);
        graphics2D.setStroke(new BasicStroke(4f));
        graphics2D.drawRect(left_x - 4, top_y - 4, WIDHT + 8, HEIGHT + 8);

        int x = right_x + 100;
        int y = bottom_y - 200;
        graphics2D.drawRect(x, y, 200, 200);
        graphics2D.setFont(new Font("Arial", Font.PLAIN, 30));
        graphics2D.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        graphics2D.drawString("NEXT", x + 60, y + 60);


    }

}
