// Import required classes
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Bank Account Management System Class
public class BankAccountSystem {

    // Method to display all accounts
    public static void displayAccounts(List<Integer> accountNumbers,
                                       List<String> customerNames,
                                       List<Double> balances) {

        System.out.println("\n========== ACCOUNT DETAILS ==========");

        for (int i = 0; i < accountNumbers.size(); i++) {

            System.out.println("Account Number : " + accountNumbers.get(i));
            System.out.println("Customer Name  : " + customerNames.get(i));
            System.out.println("Balance        : $" + balances.get(i));
            System.out.println("-------------------------------------");
        }
    }

    // Method to deposit money
    public static void depositMoney(int accountNumber, double amount,
                                    List<Integer> accountNumbers,
                                    List<Double> balances) {

        for (int i = 0; i < accountNumbers.size(); i++) {

            if (accountNumbers.get(i) == accountNumber) {

                balances.set(i, balances.get(i) + amount);

                System.out.println("Deposit Successful.");
                System.out.println("New Balance: $" + balances.get(i));
                return;
            }
        }

        System.out.println("Account not found.");
    }

    // Method to withdraw money
    public static void withdrawMoney(int accountNumber, double amount,
                                     List<Integer> accountNumbers,
                                     List<Double> balances) {

        for (int i = 0; i < accountNumbers.size(); i++) {

            if (accountNumbers.get(i) == accountNumber) {

                if (balances.get(i) >= amount) {

                    balances.set(i, balances.get(i) - amount);

                    System.out.println("Withdrawal Successful.");
                    System.out.println("Remaining Balance: $" + balances.get(i));

                } else {

                    System.out.println("Insufficient Balance.");
                }

                return;
            }
        }

        System.out.println("Account not found.");
    }

    // Method to check balance
    public static void checkBalance(int accountNumber,
                                    List<Integer> accountNumbers,
                                    List<Double> balances) {

        for (int i = 0; i < accountNumbers.size(); i++) {

            if (accountNumbers.get(i) == accountNumber) {

                System.out.println("Current Balance: $" + balances.get(i));
                return;
            }
        }

        System.out.println("Account not found.");
    }

    // Method to calculate statistics
    public static void calculateStatistics(List<Double> balances) {

        double totalMoney = 0;
        double highestBalance = balances.get(0);
        double lowestBalance = balances.get(0);
        int accountsAbove5000 = 0;

        for (double balance : balances) {

            totalMoney += balance;

            if (balance > highestBalance) {
                highestBalance = balance;
            }

            if (balance < lowestBalance) {
                lowestBalance = balance;
            }

            if (balance > 5000) {
                accountsAbove5000++;
            }
        }

        System.out.println("\n========== ACCOUNT STATISTICS ==========");
        System.out.println("Total Money           : $" + totalMoney);
        System.out.println("Highest Balance       : $" + highestBalance);
        System.out.println("Lowest Balance        : $" + lowestBalance);
        System.out.println("Accounts Above $5000  : " + accountsAbove5000);
    }

    // Main Method
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Declare variables
        int choice;
        int accountNumber;
        double amount;

        // Create Lists
        List<Integer> accountNumbers = new ArrayList<>();
        List<String> customerNames = new ArrayList<>();
        List<Double> balances = new ArrayList<>();

        // Add predefined account data
        accountNumbers.add(1001);
        customerNames.add("Ahmed");
        balances.add(5000.0);

        accountNumbers.add(1002);
        customerNames.add("Ali");
        balances.add(7500.0);

        accountNumbers.add(1003);
        customerNames.add("Sara");
        balances.add(3200.0);

        accountNumbers.add(1004);
        customerNames.add("Fatima");
        balances.add(9800.0);

        accountNumbers.add(1005);
        customerNames.add("Omar");
        balances.add(4500.0);
//tt44
        accountNumbers.add(1006);
        customerNames.add("John");
        balances.add(6500.0);

        accountNumbers.add(1007);
        customerNames.add("Mona");
        balances.add(2900.0);

        accountNumbers.add(1008);
        customerNames.add("Noor");
        balances.add(12000.0);

        accountNumbers.add(1009);
        customerNames.add("David");
        balances.add(7100.0);

        accountNumbers.add(1010);
        customerNames.add("Adam");
        balances.add(1500.0);

        // Display menu until user exits
        do {

            System.out.println("\n========== BANK ACCOUNT MENU ==========");
            System.out.println("1. Display All Accounts");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Check Account Balance");
            System.out.println("5. Display Account Statistics");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            choice = input.nextInt();

            switch (choice) {

                case 1:

                    displayAccounts(accountNumbers, customerNames, balances);
                    break;

                case 2:

                    System.out.print("Enter Account Number: ");
                    accountNumber = input.nextInt();

                    System.out.print("Enter Deposit Amount: ");
                    amount = input.nextDouble();

                    depositMoney(accountNumber, amount, accountNumbers, balances);
                    break;

                case 3:

                    System.out.print("Enter Account Number: ");
                    accountNumber = input.nextInt();

                    System.out.print("Enter Withdrawal Amount: ");
                    amount = input.nextDouble();

                    withdrawMoney(accountNumber, amount, accountNumbers, balances);
                    break;

                case 4:

                    System.out.print("Enter Account Number: ");
                    accountNumber = input.nextInt();

                    checkBalance(accountNumber, accountNumbers, balances);
                    break;

                case 5:

                    calculateStatistics(balances);
                    break;

                case 6:

                    System.out.println("Thank you for using the Bank Account Management System.");
                    break;

                default:

                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 6);

        // Close Scanner
        input.close();
    }
}