import java.util.ArrayList;
import java.util.Collections;

public class OOP {

    public static void main(String[] args) {


        Circle circle = Circle.createCircle();

        // System.out.println(circle.getArea() + " " + circle.getCircumference());

        System.out.println(circle);


        Triangle triangle = Triangle.createTriangle();

        // System.out.println(triangle.getArea() + " " + triangle.getCircumference());

        System.out.println(triangle);


        Rectangle rectangle = Rectangle.createRectangle();

        // System.out.println(rectangle.getArea() + " " + rectangle.getCircumference());

        System.out.println(rectangle);

        System.out.println("****************");

        ArrayList<Shape> shapes = new ArrayList<>();

        shapes.add(circle);
        shapes.add(triangle);
        shapes.add(rectangle);

        Collections.sort(shapes);

        for (Shape shape : shapes) {
            System.out.println(shape);
        }
    }
}
