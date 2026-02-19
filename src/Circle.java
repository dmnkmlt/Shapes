import java.util.Scanner;

public class Circle {

    private String name;
    private double radius;

    public Circle(String name, double radius) {
        this.name = name;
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

    public double getArea() {
        return this.radius * this.radius * Math.PI;
    }

    public double getCircumference() {
        return 2 * this.radius * Math.PI;
    }

    public String getName() {
        return this.name;
    }

    public double getRadius() {
        return this.radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    public void setName(String name) {
        this.name = name;
    }
}
