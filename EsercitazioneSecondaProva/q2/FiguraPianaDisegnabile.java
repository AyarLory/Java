package q2;

import Allegati.FiguraPiana;
import q1.Disegnabile;

import java.awt.*;
import java.awt.geom.Line2D;
import java.awt.geom.Point2D;

public class FiguraPianaDisegnabile extends FiguraPiana implements Disegnabile {
    public FiguraPianaDisegnabile(Point2D[] v){
        super(v);
    }
    public void disegna(Graphics g){
        Graphics2D g2 = (Graphics2D) g;

        Point2D[] v = getVertices();

        for(int i = 0; i < v.length - 1; i++){
            g2.draw(new Line2D.Double(
                    v[i].getX(),
                    v[i].getY(),
                    v[i+1].getX(),
                    v[i+1].getY()
            ));
        }
    }
    public void controlla() throws OutOfMarginException{
        throw new OutOfMarginException("Figura fuori dai margini");
    }

}
