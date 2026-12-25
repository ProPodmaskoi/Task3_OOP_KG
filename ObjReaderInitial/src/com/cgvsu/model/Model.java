package com.cgvsu.model;
import com.cgvsu.math.Vector2f;
import com.cgvsu.math.Vector3f;

import java.util.*;

public class Model {

    public ArrayList<Vector3f> vertices = new ArrayList<Vector3f>();
    public ArrayList<Vector2f> textureVertices = new ArrayList<Vector2f>();
    public ArrayList<Vector3f> normals = new ArrayList<Vector3f>();
    public ArrayList<Polygon> polygons = new ArrayList<Polygon>();


    public String getType() {
        return "Model";
    }


    public String toObjString() {
        StringBuilder sb = new StringBuilder();

        for (Vector3f v : vertices) {
            sb.append("v ").append(v.getX()).append(" ")
                    .append(v.getY()).append(" ")
                    .append(v.getZ()).append("\n");
        }
        for (Vector2f vt : textureVertices) {
            sb.append("vt ").append(vt.getX()).append(" ")
                    .append(vt.getY()).append("\n");
        }
        for (Vector3f vn : normals) {
            sb.append("vn ").append(vn.getX()).append(" ")
                    .append(vn.getY()).append(" ")
                    .append(vn.getZ()).append("\n");
        }
        for (Polygon p : polygons) {
            ArrayList<Integer> vi = p.getVertexIndices();
            ArrayList<Integer> ti = p.getTextureVertexIndices();
            ArrayList<Integer> ni = p.getNormalIndices();

            sb.append("f");
            for (int i = 0; i < vi.size(); i++) {
                sb.append(" ").append(vi.get(i) + 1);
                boolean hasT = !ti.isEmpty();
                boolean hasN = !ni.isEmpty();
                if (hasT || hasN) {
                    sb.append("/");
                    if (hasT) sb.append(ti.get(i) + 1);
                    if (hasN) sb.append("/").append(ni.get(i) + 1);
                }
            }
            sb.append("\n");
        }
        return sb.toString();
    }

    @Override
    public String toString() {
        return getType()
                + " { vertices=" + vertices.size()
                + ", textureVertices=" + textureVertices.size()
                + ", normals=" + normals.size()
                + ", polygons=" + polygons.size() + " }";
    }
}