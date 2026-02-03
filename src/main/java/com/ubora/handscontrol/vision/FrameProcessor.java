package com.ubora.handscontrol.vision;


import org.opencv.core.Mat ;

import org.opencv.imgproc.Imgproc ;
public class FrameProcessor {

    public Mat toGray(Mat frame){
        Mat gray = new Mat();
        Imgproc.cvtColor(frame,gray, Imgproc.COLOR_BGR2GRAY);
        return gray;
    }
    
    public Mat blur (Mat frame){
    
        Mat out = new Mat();
        Imgproc.GaussianBlur(frame, out, new org.opencv.core.Size(15,15), 0);
        return out;
     }
}
