import java.awt.Rectangle;
import java.util.ArrayList;
public class BigRectLister {
    public static void main(String[] args) {
        ArrayList<Rectangle> rects = new ArrayList<Rectangle>();
        BigRectangleFilter filter = new BigRectangleFilter();
        rects.add(new Rectangle(1, 1));
        rects.add(new Rectangle(2, 3));
        rects.add(new Rectangle(5, 5));
        rects.add(new Rectangle(6, 1));
        rects.add(new Rectangle(3, 2));
        rects.add(new Rectangle(4, 4));
        rects.add(new Rectangle(2, 5));
        rects.add(new Rectangle(7, 1));
        rects.add(new Rectangle(1, 1));
        for(Rectangle rect : rects){
            if(filter.accept(rect)){
                System.out.println(rect);
            }
        }
    }
}
