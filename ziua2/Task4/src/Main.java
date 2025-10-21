import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Shape> shapes = new ArrayList<>();
        shapes.add(new Circle(4));
        shapes.add(new Square(5));
        shapes.add(new Rectangle(5, 7));
        shapes.add(new Circle(6));
        shapes.add(new Square(8));
        shapes.add(new Rectangle(4, 9.4));
        shapes.add(new Rectangle(9, 6.32));
        for (Shape shape : shapes) {
            System.out.println(shape.getArea());
        }
    }
}