package com.ubora.handscontrol.camera;


import org.opencv.core.Mat;
import org.opencv.videoio.VideoCapture;
import org.opencv.videoio.Videoio;


public class CameraService {

    private VideoCapture capture;

public boolean start(int index) {
    capture = new VideoCapture(index, Videoio.CAP_DSHOW);

    capture.set(Videoio.CAP_PROP_FRAME_WIDTH, 640);
    capture.set(Videoio.CAP_PROP_FRAME_HEIGHT, 480);

    return capture.isOpened();
}


    public Mat getFrame() {
        Mat frame = new Mat();
        capture.read(frame);
        return frame;
    }

    public void stop() {
        capture.release();
    }
}
