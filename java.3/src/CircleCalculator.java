import java.util.Scanner;

public class CircleCalculator {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double radius;
        double area;
        double circumference;
        double pi = 3.14;
        String classification;

        System.out.print("Enter the radius: ");
        radius = input.nextDouble();

        if (radius <= 0) {
            System.out.println("Invalid radius. Radius must be greater than zero.");
        } else {

            area = pi * radius * radius;
            circumference = 2 * pi * radius;

            if (radius < 5) {
                classification = "Small Circle";
            } else if (radius <= 15) {
                classification = "Medium Circle";
            } else {
                classification = "Large Circle";
            }

            System.out.println("Radius: " + radius);
            System.out.println("Area: " + area);
            System.out.println("Circumference: " + circumference);
            System.out.println("Classification: " + classification);
        }

        input.close();
    }
}