package q3;

import q1.Disegnabile;
import q2.NotDrawableException;
import q2.OutOfMarginException;

import java.awt.*;
import java.util.function.*;

public class Disegnatore<T> {
    private T store = null;
    private T max = null;

    private Bordo<T> bordo;
    private Misura<T> misura;

    public Disegnatore(Bordo<T> bordo, Misura<T> misura){
        this.bordo = bordo;
        this.misura = misura;
    }

    public T getMax(){
        return max;
    }

    public void disegna(T og, int x, int y, Graphics g) throws OutOfMarginException{
        Rectangle R = new Rectangle(0,0,x,y);

        if(store != og &&(
                max == null ||
                        misura.getMisura(og) >
                                misura.getMisura(max)
        )){
            max = og;
        }
        Rectangle B = bordo.getBordo(og);

        if(!R.contains(B)){
            throw new OutOfMarginException();
        }
        if(og instanceof Disegnabile){
            ((Disegnabile) og).disegna(g);
            return;
        }
        if(store != og){
            store = og;
            throw new NotDrawableException();
        } else {
            store = null;
            g.drawRect(B.x,B.y,B.width,B.height);
        }
    }
}

