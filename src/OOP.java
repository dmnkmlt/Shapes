public class OOP {

    public static void main(String[] args) {


        Circle circle = Circle.createCircle();

        System.out.println(circle.getArea() + " " + circle.getCircumference());


        Triangle triangle = Triangle.createTriangle();

        System.out.println(triangle.getArea() + " " + triangle.getCircumference());


        Rectangle rectangle = Rectangle.createRectangle();

        System.out.println(rectangle.getArea() + " " + rectangle.getCircumference());
    }
}
