import java.util.Scanner;

public class Rectangle {

    private String name;
    private double sideA;
    private double sideB;

    public Rectangle(String name, double sideA, double sideB) {
        this.name = name;
        this.sideA = sideA;
        this.sideB = sideB;
    }

    public static Rectangle createRectangle() {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Rectangle name: ");
        String name = scanner.nextLine();
        System.out.println();

        System.out.print("Side A: ");
        double sideA = Double.parseDouble(scanner.nextLine());
        System.out.println();

        System.out.print("Side B: ");
        double sideB = Double.parseDouble(scanner.nextLine());
        System.out.println();

        return new Rectangle(name, sideA, sideB);

    }

    public double getArea() {

        return this.sideA * this.sideB;
    }

    public double getCircumference() {
        return (this.sideA + this.sideB) * 2;
    }

    public String getName() {
        return this.name;
    }

    public double getSideA() {
        return this.sideA;
    }

    public double getSideB() {
        return this.sideB;
    }

    public void setSides(double sideA, double sideB, double sideC) {
        this.sideA = sideA;
        this.sideB = sideB;
    }

    public void setName(String name) {
        this.name = name;
    }
}
