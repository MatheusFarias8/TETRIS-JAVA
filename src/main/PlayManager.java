package main;

import java.awt.*;

public class PlayManager {

    final int WIDHT = 360;
    final int HEIGHT = 600;
    public static int left_x;
    public static int right_x;
    public static int top_y;
    public static int bottom_y;

    public PlayManager() {

        left_x = (GamePanel.WIDTH/2) - (WIDHT/2);
        right_x = left_x + WIDHT;
        top_y = 50;
        bottom_y = top_y + HEIGHT;

    }

    public void update() {


    }

    public void draw(Graphics2D graphics2D) {


    }

}
