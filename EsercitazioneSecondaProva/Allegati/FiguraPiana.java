package Allegati;

import java.awt.geom.Point2D;

public class FiguraPiana {

    public FiguraPiana(Point2D[] v) {
        vertices = new Point2D[v.length];
        for (int i = 0; i < v.length; i++) {
            vertices[i] = new Point2D.Double(v[i].getX(), v[i].getY());
        }
    }

    public Point2D[] getVertices() {
         Point2D[] v = new Point2D[vertices.length];
         for (int i = 0; i < vertices.length; i++) {
             v[i] = new Point2D.Double(vertices[i].getX(), vertices[i].getY());
         }
         return v;
    }

    private Point2D[] vertices;
}
