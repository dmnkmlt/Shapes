import java.util.Scanner;

public class Triangle extends Shape {

    private double sideA;
    private double sideB;
    private double sideC;

    public Triangle(String name, double sideA, double sideB, double sideC) {
        super(name);
        this.sideA = sideA;
        this.sideB = sideB;
        this.sideC = sideC;
    }

    public static Triangle createTriangle() {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Triangle name: ");
        String name = scanner.nextLine();
        System.out.println();

        System.out.print("Side A: ");
        double sideA = Double.parseDouble(scanner.nextLine());
        System.out.println();

        System.out.print("Side B: ");
        double sideB = Double.parseDouble(scanner.nextLine());
        System.out.println();

        System.out.print("Side C: ");
        double sideC = Double.parseDouble(scanner.nextLine());
        System.out.println();

        return new Triangle(name, sideA, sideB, sideC);

    }

    @Override
    public double getArea() {

        double circumference = this.getCircumference();

        double partA = circumference - this.sideA;
        double partB = circumference - this.sideB;
        double partC = circumference - this.sideC;

        return Math.sqrt( circumference * partA * partB * partC );
    }

    @Override
    public double getCircumference() {
        return (this.sideA + this.sideB + this.sideC);
    }

    public double getSideA() {
        return this.sideA;
    }

    public double getSideB() {
        return this.sideB;
    }

    public double getSideC() {
        return this.sideC;
    }

    public void setSides(double sideA, double sideB, double sideC) {
        this.sideA = sideA;
        this.sideB = sideB;
        this.sideC = sideC;
    }

    @Override
    public String toString(){
        return super.getName().concat(" is a triangle");
    }
}
