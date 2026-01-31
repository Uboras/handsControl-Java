package com.ubora.handscontrol;

import org.opencv.core.Core;
import org.opencv.core.Mat;
import org.opencv.videoio.VideoCapture;
import org.opencv.highgui.HighGui;

public class CameraView {

    public static void main(String[] args) {

        System.loadLibrary(Core.NATIVE_LIBRARY_NAME);

        VideoCapture cam = new VideoCapture(0);

        if (!cam.isOpened()) {
            System.out.println("❌ No se pudo abrir la cámara");
            return;
        }

        System.out.println("✅ Cámara detectada!");

        Mat frame = new Mat();

        while (true) {

            cam.read(frame);

            if (frame.empty()) {
                System.out.println("Frame vacío");
                break;
            }

            HighGui.imshow("HandsControl - Cam", frame);

            // salir con ESC
            if (HighGui.waitKey(30) == 27) {
                break;
            }
        }

        cam.release();
        HighGui.destroyAllWindows();
    }
}
