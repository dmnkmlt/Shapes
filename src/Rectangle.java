import java.util.Scanner;

public class Rectangle extends Shape{

    private double sideA;
    private double sideB;

    public Rectangle(String name, double sideA, double sideB) {
        super(name);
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

    @Override
    public double getArea() {
        return this.sideA * this.sideB;
    }

    @Override
    public double getCircumference() {
        return (this.sideA + this.sideB) * 2;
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

    @Override
    public String toString(){
        return super.getName().concat(" is a rectangle");
    }
}
