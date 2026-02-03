package com.ubora.handscontrol.model;

import org.bytedeco.tensorflowlite.Interpreter;
import org.bytedeco.tensorflowlite.TfLiteModel;
import org.bytedeco.tensorflowlite.TfLiteInterpreterOptions;

import java.nio.ByteBuffer;
import java.nio.file.Files;
import java.nio.file.Paths;

public class TFLiteModel {

    private Interpreter interpreter;

    public TFLiteModel(String modelPath) throws Exception {

        byte[] modelBytes = Files.readAllBytes(Paths.get(modelPath));

        ByteBuffer buffer = ByteBuffer.allocateDirect(modelBytes.length);
        buffer.put(modelBytes);
        buffer.rewind();

        // ✅ Forma correcta en Bytedeco
        TfLiteModel model = TfLiteModelCreate(modelBytes);

        TfLiteInterpreterOptions options = new TfLiteInterpreterOptions();

        interpreter = new Interpreter(options);
    }

    public Interpreter getInterpreter() {
        return interpreter;
    }
}
