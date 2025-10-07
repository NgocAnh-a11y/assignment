import java.awt.*;

public class Square extends Rectangle {

    public Square(Point centerPoint, double side) {
        super(centerPoint, side, side);
    }

    @Override
    public String getInfo() {
        return "Square - centerPoint: " + centerPoint + ", Side: " + width;
    }
}
