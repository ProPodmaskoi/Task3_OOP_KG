package com.cgvsu.objwriter;

import com.cgvsu.math.Vector2f;
import com.cgvsu.math.Vector3f;
import com.cgvsu.model.Model;
import com.cgvsu.model.Polygon;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;

class ObjWriterTest {

    @Test
    void testWriteEmptyModel() {
        Model model = new Model();
        String result = ObjWriter.write(model);
        Assertions.assertEquals("", result);
    }

    @Test
    void testWriteNullModel() {
        try {
            ObjWriter.write(null);
            Assertions.fail();
        } catch (ObjWriterException e) {
            Assertions.assertEquals("Model is null.", e.getMessage());
        }
    }

    @Test
    void testWriteVertex() {
        Model model = new Model();
        model.vertices.add(new Vector3f(1.0f, 2.0f, 3.0f));
        String result = ObjWriter.write(model);
        Assertions.assertEquals("v 1.0 2.0 3.0\n", result);
    }

    @Test
    void testWriteTextureVertex() {
        Model model = new Model();
        model.textureVertices.add(new Vector2f(0.5f, 0.25f));
        String result = ObjWriter.write(model);
        Assertions.assertEquals("vt 0.5 0.25\n", result);
    }

    @Test
    void testWriteNormal() {
        Model model = new Model();
        model.normals.add(new Vector3f(0.0f, 1.0f, 0.0f));
        String result = ObjWriter.write(model);
        Assertions.assertEquals("vn 0.0 1.0 0.0\n", result);
    }

    @Test
    void testWritePolygonOnlyVertices() {
        Model model = new Model();
        Polygon polygon = new Polygon();
        polygon.setVertexIndices(new ArrayList<>(Arrays.asList(0, 1, 2)));
        model.polygons.add(polygon);

        String result = ObjWriter.write(model);
        Assertions.assertEquals("f 1 2 3\n", result);
    }

    @Test
    void testWritePolygonWithTexture() {
        Model model = new Model();
        Polygon polygon = new Polygon();
        polygon.setVertexIndices(new ArrayList<>(Arrays.asList(0, 1, 2)));
        polygon.setTextureVertexIndices(new ArrayList<>(Arrays.asList(0, 1, 2)));
        model.polygons.add(polygon);

        String result = ObjWriter.write(model);
        Assertions.assertEquals("f 1/1 2/2 3/3\n", result);
    }

    @Test
    void testWritePolygonWithNormal() {
        Model model = new Model();
        Polygon polygon = new Polygon();
        polygon.setVertexIndices(new ArrayList<>(Arrays.asList(0, 1, 2)));
        polygon.setNormalIndices(new ArrayList<>(Arrays.asList(0, 1, 2)));
        model.polygons.add(polygon);

        String result = ObjWriter.write(model);
        Assertions.assertEquals("f 1//1 2//2 3//3\n", result);
    }

    @Test
    void testWritePolygonWithTextureAndNormal() {
        Model model = new Model();
        Polygon polygon = new Polygon();
        polygon.setVertexIndices(new ArrayList<>(Arrays.asList(0, 1, 2)));
        polygon.setTextureVertexIndices(new ArrayList<>(Arrays.asList(0, 1, 2)));
        polygon.setNormalIndices(new ArrayList<>(Arrays.asList(0, 1, 2)));
        model.polygons.add(polygon);

        String result = ObjWriter.write(model);
        Assertions.assertEquals("f 1/1/1 2/2/2 3/3/3\n", result);
    }

    @Test
    void testWritePolygonLessThanThreeVertices() {
        Model model = new Model();
        Polygon polygon = new Polygon();
        polygon.setVertexIndices(new ArrayList<>(Arrays.asList(0, 1, 2)));
        // Обходим assert в Polygon: меняем список через геттер
        polygon.getVertexIndices().clear();
        polygon.getVertexIndices().add(0);
        polygon.getVertexIndices().add(1);
        model.polygons.add(polygon);

        try {
            ObjWriter.write(model);
            Assertions.fail();
        } catch (ObjWriterException e) {
            Assertions.assertEquals("Polygon has less than 3 vertices.", e.getMessage());
        }
    }

    @Test
    void testWritePolygonTextureSizeMismatch() {
        Model model = new Model();
        Polygon polygon = new Polygon();
        polygon.setVertexIndices(new ArrayList<>(Arrays.asList(0, 1, 2)));
        // Обходим assert в Polygon: добавляем неполный список текстур
        polygon.getTextureVertexIndices().add(0);
        polygon.getTextureVertexIndices().add(1);
        model.polygons.add(polygon);

        try {
            ObjWriter.write(model);
            Assertions.fail();
        } catch (ObjWriterException e) {
            Assertions.assertEquals("Texture indices size does not match vertex indices size.", e.getMessage());
        }
    }

    @Test
    void testWritePolygonNormalSizeMismatch() {
        Model model = new Model();
        Polygon polygon = new Polygon();
        polygon.setVertexIndices(new ArrayList<>(Arrays.asList(0, 1, 2)));
        // Обходим assert в Polygon: добавляем неполный список нормалей
        polygon.getNormalIndices().add(0);
        polygon.getNormalIndices().add(1);
        model.polygons.add(polygon);

        try {
            ObjWriter.write(model);
            Assertions.fail();
        } catch (ObjWriterException e) {
            Assertions.assertEquals("Normal indices size does not match vertex indices size.", e.getMessage());
        }
    }

    @Test
    void testWriteNullVertex() {
        Model model = new Model();
        model.vertices.add(null);
        try {
            ObjWriter.write(model);
            Assertions.fail();
        } catch (ObjWriterException e) {
            Assertions.assertEquals("Vertex is null.", e.getMessage());
        }
    }

    @Test
    void testWriteNullTextureVertex() {
        Model model = new Model();
        model.textureVertices.add(null);
        try {
            ObjWriter.write(model);
            Assertions.fail();
        } catch (ObjWriterException e) {
            Assertions.assertEquals("Texture vertex is null.", e.getMessage());
        }
    }

    @Test
    void testWriteNullNormal() {
        Model model = new Model();
        model.normals.add(null);
        try {
            ObjWriter.write(model);
            Assertions.fail();
        } catch (ObjWriterException e) {
            Assertions.assertEquals("Normal is null.", e.getMessage());
        }
    }

    @Test
    void testWriteNullPolygon() {
        Model model = new Model();
        model.polygons.add(null);
        try {
            ObjWriter.write(model);
            Assertions.fail();
        } catch (ObjWriterException e) {
            Assertions.assertEquals("Polygon is null.", e.getMessage());
        }
    }

    @Test
    void testWriteFullModel() {
        Model model = new Model();
        model.vertices.add(new Vector3f(0.0f, 0.0f, 0.0f));
        model.vertices.add(new Vector3f(1.0f, 0.0f, 0.0f));
        model.vertices.add(new Vector3f(0.0f, 1.0f, 0.0f));

        model.textureVertices.add(new Vector2f(0.0f, 0.0f));
        model.textureVertices.add(new Vector2f(1.0f, 0.0f));
        model.textureVertices.add(new Vector2f(0.0f, 1.0f));

        model.normals.add(new Vector3f(0.0f, 0.0f, 1.0f));

        Polygon polygon = new Polygon();
        polygon.setVertexIndices(new ArrayList<>(Arrays.asList(0, 1, 2)));
        polygon.setTextureVertexIndices(new ArrayList<>(Arrays.asList(0, 1, 2)));
        polygon.setNormalIndices(new ArrayList<>(Arrays.asList(0, 0, 0)));
        model.polygons.add(polygon);

        String expected =
                "v 0.0 0.0 0.0\n" +
                        "v 1.0 0.0 0.0\n" +
                        "v 0.0 1.0 0.0\n" +
                        "vt 0.0 0.0\n" +
                        "vt 1.0 0.0\n" +
                        "vt 0.0 1.0\n" +
                        "vn 0.0 0.0 1.0\n" +
                        "f 1/1/1 2/2/1 3/3/1\n";

        Assertions.assertEquals(expected, ObjWriter.write(model));
    }
}