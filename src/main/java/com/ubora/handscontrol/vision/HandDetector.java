package com.ubora.handscontrol.vision;

import org.opencv.core.*;
import org.opencv.imgproc.Imgproc;
import java.util.ArrayList;
import java.util.List;
import org.opencv.imgproc.Moments;

public class HandDetector {

    public Point detect(Mat frame) {

        Mat hsv = new Mat();
        Imgproc.cvtColor(frame, hsv, Imgproc.COLOR_BGR2HSV);

        // Rango piel básico
        Scalar low  = new Scalar(0, 30, 60);
        Scalar high = new Scalar(20, 150, 255);

        Mat mask = new Mat();
        Core.inRange(hsv, low, high, mask);

        // limpiar ruido
        Imgproc.GaussianBlur(mask, mask, new Size(9,9), 0);

        List<MatOfPoint> contours = new ArrayList<>();
        Imgproc.findContours(mask, contours, new Mat(),
                Imgproc.RETR_EXTERNAL,
                Imgproc.CHAIN_APPROX_SIMPLE);

        if (contours.isEmpty())
            return null;

        // contorno más grande
        double max = 0;
        MatOfPoint best = null;

        for (MatOfPoint c : contours) {
            double area = Imgproc.contourArea(c);
            if (area > max) {
                max = area;
                best = c;
            }
        }

        if (best == null)
            return null;

        Moments m = Imgproc.moments(best);
        int cx = (int) (m.m10 / m.m00);
        int cy = (int) (m.m01 / m.m00);

        // dibujo debug
        Imgproc.circle(frame, new Point(cx, cy), 10,
                new Scalar(0,255,0), -1);

        return new Point(cx, cy);
    }
}
