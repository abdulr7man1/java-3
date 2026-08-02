import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ProductInventorySystem {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        List<String> productNames = new ArrayList<>();
        List<Double> productPrices = new ArrayList<>();
        List<Integer> productQuantities = new ArrayList<>();

        for (int i = 0; i < 10; i++) {
            System.out.println("Product " + (i + 1));

            System.out.print("Enter product name: ");
            productNames.add(input.nextLine());

            System.out.print("Enter product price: ");
            productPrices.add(input.nextDouble());

            System.out.print("Enter product quantity: ");
            productQuantities.add(input.nextInt());

            input.nextLine();
        }

        double totalValue = calculateTotalValue(productPrices, productQuantities);

        int[] stockCounts = countStockStatus(productQuantities);

        String expensiveProduct = findMostExpensiveProduct(productNames, productPrices);

        displayReport(productNames, productPrices, productQuantities,
                totalValue, stockCounts[0], stockCounts[1], expensiveProduct);

        input.close();
    }

    public static double calculateTotalValue(List<Double> prices, List<Integer> quantities) {

        double total = 0;

        for (int i = 0; i < prices.size(); i++) {
            total += prices.get(i) * quantities.get(i);
        }

        return total;
    }

    public static String checkStockStatus(int quantity) {

        if (quantity > 10) {
            return "High Stock";
        } else if (quantity >= 1) {
            return "Available";
        } else {
            return "Out of Stock";
        }
    }

    public static int[] countStockStatus(List<Integer> quantities) {

        int available = 0;
        int outOfStock = 0;

        for (int quantity : quantities) {

            if (quantity == 0) {
                outOfStock++;
            } else {
                available++;
            }
        }

        return new int[]{available, outOfStock};
    }

    public static String findMostExpensiveProduct(List<String> names, List<Double> prices) {

        double highestPrice = prices.get(0);
        String product = names.get(0);

        for (int i = 1; i < prices.size(); i++) {

            if (prices.get(i) > highestPrice) {
                highestPrice = prices.get(i);
                product = names.get(i);
            }
        }

        return product;
    }

    public static void displayReport(List<String> names,
                                     List<Double> prices,
                                     List<Integer> quantities,
                                     double totalValue,
                                     int available,
                                     int outOfStock,
                                     String expensiveProduct) {

        System.out.println("\nInventory Report");

        for (int i = 0; i < names.size(); i++) {

            System.out.println("Product: " + names.get(i));
            System.out.println("Price: " + prices.get(i));
            System.out.println("Quantity: " + quantities.get(i));
            System.out.println("Stock Status: " + checkStockStatus(quantities.get(i)));
            System.out.println();
        }

        System.out.println("Total Inventory Value: " + totalValue);
        System.out.println("Available Products: " + available);
        System.out.println("Out of Stock Products: " + outOfStock);
        System.out.println("Most Expensive Product: " + expensiveProduct);
    }
}