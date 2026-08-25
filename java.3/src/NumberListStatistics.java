import java.util.ArrayList;
import java.util.List;

public class NumberListStatistics {


    public static void main() {


        List<Integer> numbers = new ArrayList<>();
        numbers.add(10);
        numbers.add(-5);
        numbers.add(0);
        numbers.add(8);
        numbers.add(15);
        numbers.add(-12);
        numbers.add(20);
        numbers.add(7);
        numbers.add(-9);
        numbers.add(4);
        numbers.add(13);
        numbers.add(-2);
        numbers.add(18);
        numbers.add(25);
        numbers.add(-30);
        numbers.add(11);
        numbers.add(6);
        numbers.add(-1);
        numbers.add(9);
        numbers.add(14);

        int sum = 0;
        int evenCount = 0;
        int oddCount = 0;
        int positiveCount = 0;
        int negativeCount = 0;

        int largest = numbers.get(0);
        int smallest = numbers.get(0);

        for (int number : numbers) {

            sum += number;

            if (number % 2 == 0) {
                evenCount++;
            } else {
                oddCount++;
            }

            if (number > 0) {
                positiveCount++;
            } else if (number < 0) {
                negativeCount++;
            }

            if (number > largest) {
                largest = number;
            }

            if (number < smallest) {
                smallest = number;
            }
        }
//s
        double average = (double) sum / numbers.size();

        System.out.println("Numbers:");
        for (int number : numbers) {
            System.out.print(number + " ");
        }

        System.out.println("\n\nSum: " + sum);
        System.out.println("Average: " + average);
        System.out.println("Largest Number: " + largest);
        System.out.println("Smallest Number: " + smallest);
        System.out.println("Even Numbers: " + evenCount);
        System.out.println("Odd Numbers: " + oddCount);
        System.out.println("Positive Numbers: " + positiveCount);
        System.out.println("Negative Numbers: " + negativeCount);
    }
}