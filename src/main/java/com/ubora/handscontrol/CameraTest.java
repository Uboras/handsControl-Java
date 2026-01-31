package com.ubora.handscontrol;

import org.opencv.core.Core;
import org.opencv.core.Mat;
import org.opencv.videoio.VideoCapture;

public class CameraTest {

    public static void main(String[] args) {

        // 1. Cargar OpenCV
        System.loadLibrary(Core.NATIVE_LIBRARY_NAME);

        // 2. Abrir cámara 0
        VideoCapture cam = new VideoCapture(0);

        if (!cam.isOpened()) {
            System.out.println("❌ No se pudo abrir la cámara");
            return;
        }

        System.out.println("✅ Cámara abierta!");

        Mat frame = new Mat();

        int contador = 0;

        while (contador < 100) {   // prueba corta
            cam.read(frame);

            if (!frame.empty()) {
                System.out.println(
                    "Frame capturado: " +
                    frame.width() + "x" + frame.height()
                );
            }

            contador++;
        }

        cam.release();
    }
}
