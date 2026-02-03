package com.ubora.handscontrol.app;

import com.ubora.handscontrol.camera.CameraService;
import com.ubora.handscontrol.control.MouseController;
import com.ubora.handscontrol.model.TFLiteModel;
import com.ubora.handscontrol.ui.Window;

import com.ubora.handscontrol.vision.TFHandDetector;

import org.opencv.core.Mat;
import org.opencv.core.Point;

public class HandsApp {

    public static void main(String[] args) throws InterruptedException, Exception {
        System.load("D:/opencv/build/java/x64/opencv_java4130.dll");
       
try (TFLiteModel model = new TFLiteModel("model/hand_detector.tflite")) {
        TFHandDetector detector = new TFHandDetector(model.getInterpreter());
        
        CameraService cam = new CameraService();
        MouseController mouse = new MouseController();

        if (!cam.start(0)) {
            System.out.println("No hay cámara disponible");
            return;
        }

        // ===== Ventana única =====
        Window win = new Window("Hands Control");

        // ===== LOOP PRINCIPAL =====
        while (true) {

            Mat frame = cam.getFrame();

            if (frame == null || frame.empty()) {
                Thread.sleep(10);
                continue;
            }

            // --- detectar mano ---
            Point p = detector.detect(frame);

            if (p != null) {
                 org.opencv.imgproc.Imgproc.circle(frame, p, 10, new org.opencv.core.Scalar(0, 255, 0), 2);
                float normX = (float) p.x / frame.width();
                float normY = (float) p.y / frame.height();

                mouse.move(normX, normY);
            }

            // --- mostrar ---
            win.show(frame);

            // 👉 fundamental para no matar CPU
            Thread.sleep(30);
        }

        // (nunca llega acá por ahora)
        // cam.stop();
        // win.close();
        } catch (Exception e) {
        System.err.println("Error en la ejecución: " + e.getMessage());
        e.printStackTrace();
    }
}
}