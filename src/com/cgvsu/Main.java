package com.cgvsu;

import com.cgvsu.math.Vector3f;
import com.cgvsu.model.Model;
import com.cgvsu.model.Polygon;
import com.cgvsu.objreader.ObjReader;
import com.cgvsu.objwriter.ObjWriter;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) throws IOException {
        Path fileName = Path.of("WrapBody.obj");
        String fileContent = Files.readString(fileName);

        // Читаем модель из файла
        Model model = ObjReader.read(fileContent);

        // Вычисляем нормали
        model.computeNormals();

        // Записываем результат через ObjWriter
        ObjWriter.write(model, "WrapBodyResult.obj");

        System.out.println("OBJ file with computed normals saved to result.obj");
    }
}
