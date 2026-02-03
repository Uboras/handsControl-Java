package com.ubora.handscontrol.vision;

import org.bytedeco.javacpp.FloatPointer;
import org.bytedeco.tensorflowlite.TfLiteInterpreter;
import org.bytedeco.tensorflowlite.TfLiteTensor;
import org.opencv.core.Mat;
import org.opencv.core.Point;
import org.opencv.core.Size;
import org.opencv.imgproc.Imgproc;

import static org.bytedeco.tensorflowlite.global.tensorflowlite.*;

public class TFHandDetector {

    // Cambiamos a TfLiteInterpreter (el de Bytedeco)
    private final TfLiteInterpreter interpreter;
    private final int inputWidth = 224; // Ajusta según tu modelo
    private final int inputHeight = 224;

    public TFHandDetector(TfLiteInterpreter interpreter) {
        this.interpreter = interpreter;
    }

    public Point detect(Mat frame) {
        if (frame.empty()) return new Point(0, 0);

        // 1. Preprocesamiento: Redimensionar y convertir a Float
        Mat resized = new Mat();
        Imgproc.resize(frame, resized, new Size(inputWidth, inputHeight));
        
        // Convertir a CV_32FC3 (Float 32 bits, 3 canales RGB)
        resized.convertTo(resized, org.opencv.core.CvType.CV_32FC3);
        
        // Normalización (opcional, ej: de [0,255] a [0,1] o [-1,1])
        // Core.divide(resized, new Scalar(255.0), resized); 

        // 2. Preparar el Tensor de entrada
        TfLiteTensor inputTensor = TfLiteInterpreterGetInputTensor(interpreter, 0);
        
        // Creamos un FloatPointer para copiar los datos del Mat al Tensor
        float[] floatData = new float[(int) (resized.total() * resized.channels())];
        resized.get(0, 0, floatData);
        FloatPointer inputPtr = new FloatPointer(floatData);

        // Copiar datos a la memoria nativa del tensor
        TfLiteTensorCopyFromBuffer(inputTensor, inputPtr, floatData.length * 4L); // 4 bytes por float

        // 3. Inferencia Real
        if (TfLiteInterpreterInvoke(interpreter) != kTfLiteOk) {
            System.err.println("Error al ejecutar la inferencia");
            return new Point(0, 0);
        }

        // 4. Obtener resultados (Post-procesado)
        // Asumiendo que el output es un tensor con coordenadas [x, y]
        TfLiteTensor outputTensor = TfLiteInterpreterGetOutputTensor(interpreter, 0);
        FloatPointer outputPtr = new FloatPointer(TfLiteTensorData(outputTensor));

        // Leemos los dos primeros valores (X e Y normalizados entre 0 y 1)
        float x = outputPtr.get(0);
        float y = outputPtr.get(1);

        // Escalar de nuevo al tamaño original del frame
        return new Point(x * frame.width(), y * frame.height());
    }
}