import java.util.ArrayList;

public class MainProgram {
    public static void main(String[] args) {
        ArrayList<Shape> shapesList = new ArrayList();

        shapesList.add(new Rectangle(new Point(2, 4), 5, 7));
        shapesList.add(new Square(new Point(5, 3), 7));
        shapesList.add(new Circle(new Point(1, 3), 6));

        System.out.println("So hinh duoc khoi tao: " + Shape.getCount());

        System.out.println("Danh sach cac hinh da khoi tao: ");
        for (Shape s : shapesList) {
            System.out.println(s.getInfo());
        }

        System.out.println("Danh sach tam diem: ");
        for (Shape s : shapesList) {
            System.out.println(s.getCenterPoint());
        }
    }
}
