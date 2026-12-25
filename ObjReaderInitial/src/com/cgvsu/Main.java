package com.cgvsu;

import com.cgvsu.model.Model;
import com.cgvsu.objreader.ObjReader;
import com.cgvsu.objwriter.ObjWriter;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Main {

    public static void main(String[] args) throws IOException {
        Path fileName = Paths.get(
                "D:/Мусор из гугла/CGVSU-main/3DModels/Faceform/WrapHead.obj"
        );
        String fileContent = new String(
                Files.readAllBytes(fileName),
                StandardCharsets.UTF_8
        );

        System.out.println("Loading model ...");
        Model model = ObjReader.read(fileContent);


        System.out.println(model);

        String written = ObjWriter.write(model);
        Path output = Paths.get("output.obj");
        Files.write(output, written.getBytes(StandardCharsets.UTF_8));
        System.out.println("Model written to: " + output.toAbsolutePath());
    }
}