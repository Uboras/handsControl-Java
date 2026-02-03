package com.ubora.handscontrol.control;



import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.Dimension;

public class MouseController {

    private Robot robot;
    private Dimension screen;

    public MouseController() {
        try {
            robot = new Robot();
            screen = Toolkit.getDefaultToolkit().getScreenSize();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void move(float normX, float normY) {
        // normX y normY vienen entre 0 y 1
        int x = (int) (normX * screen.width);
        int y = (int) (normY * screen.height);

        robot.mouseMove(x, y);
    }
}
