package com.ubora.handscontrol.vision;

import org.opencv.core.Point;

public class GestureInterpreter {

    public boolean isClick(Point thumb, Point index) {

        double dist = Math.hypot(
            thumb.x - index.x,
            thumb.y - index.y
        );

        return dist < 40;
    }
}
