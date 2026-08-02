import java.util.Scanner;

public class TrapezoidCalculator {

    public static void main() {
        Scanner input = new Scanner(System.in);

        double base1;
        double base2;
        double height;
        double leg1;
        double leg2;
        double area;

        double perimeter;
        String classification;

        System.out.print("Enter Base 1: ");
        base1 = input.nextDouble();

        System.out.print("Enter Base 2: ");
        base2 = input.nextDouble();

        System.out.print("Enter Height: ");
        height = input.nextDouble();

        System.out.print("Enter Leg 1: ");
        leg1 = input.nextDouble();

        System.out.print("Enter Leg 2: ");
        leg2 = input.nextDouble();

        if (base1 <= 0 || base2 <= 0 || height <= 0 || leg1 <= 0 || leg2 <= 0) {

            System.out.println("Invalid input. All measurements must be greater than zero.");

        } else {
            area = ((base1 + base2) * height) / 2;
            perimeter = base1 + base2 + leg1 + leg2;
            if (perimeter < 30) {
                classification = "Small Trapezoid";
            } else if (perimeter <= 60) {
                classification = "Medium Trapezoid";
            } else {
                classification = "Large Trapezoid";
            }
            System.out.println("\n----- Trapezoid Information -----");
            System.out.println("Base 1: " + base1);
            System.out.println("Base 2: " + base2);
            System.out.println("Height: " + height);
            System.out.println("Leg 1: " + leg1);
            System.out.println("Leg 2: " + leg2);

            System.out.println("Area: " + area);
            System.out.println("Perimeter: " + perimeter);
            System.out.println("Classification: " + classification);
        }

        input.close();
    }
}