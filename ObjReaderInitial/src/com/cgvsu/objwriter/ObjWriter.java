package com.cgvsu.objwriter;

import com.cgvsu.model.Model;

public class ObjWriter {

    public static String write(Model model) {
        if (model == null) {
            throw new ObjWriterException("Model is null.");
        }
        return model.toObjString();
    }
}