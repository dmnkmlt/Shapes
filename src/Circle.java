import java.util.Scanner;

public class Circle extends Shape{

    double radius;

    public Circle(String name, double radius) {
        super(name);
        this.radius = radius;
    }

    public static Circle createCircle() {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Circle name: ");
        String name = scanner.nextLine();
        System.out.println();

        System.out.print("Circle radius: ");
        double radius = Double.parseDouble(scanner.nextLine());

        return new Circle(name, radius);

    }

    @Override
    public double getArea() {
        return this.radius * this.radius * Math.PI;
    }

    @Override
    public double getCircumference() {
        return 2 * this.radius * Math.PI;
    }

    public double getRadius() {
        return this.radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    @Override
    public String toString(){
        return super.getName().concat(" is a circle");
    }
}
