import java.awt.Rectangle;
public class BigRectangleFilter implements Filter{
    @Override
    public boolean accept(Object x){
        return x instanceof Rectangle && 2 * (((Rectangle)x).getWidth() +  ((Rectangle)x).getHeight()) > 10;
    }
}