public class EmployeeSalaryCalculator {

    public static void main(String[] args) {

        String employeeName = "John Smith";
        double basicSalary = 12 ;
        double bonus = 300;
        double deduction = 150;

        double netSalary = calculateNetSalary(basicSalary, bonus, deduction);

        String salaryStatus = checkSalaryStatus(netSalary);

        displaySalaryDetails(employeeName, basicSalary, bonus, deduction, netSalary, salaryStatus);
    }

    public static double calculateNetSalary(double basicSalary, double bonus, double deduction) {
        return basicSalary + bonus - deduction;
    }

    public static String checkSalaryStatus(double netSalary) {

        if (netSalary < 500) {
            return "Low Salary";
        } else if (netSalary <= 1500) {
            return "Medium Salary";
        } else {
            return "High Salary";
        }
    }

    public static void displaySalaryDetails(String employeeName,
                                            double basicSalary,
                                            double bonus,
                                            double deduction,
                                            double netSalary,
                                            String salaryStatus) {

        System.out.println("Employee Name: " + employeeName);
        System.out.println("Basic Salary: " + basicSalary);
        System.out.println("Bonus: " + bonus);
        System.out.println("Deduction: " + deduction);
        System.out.println("Net Salary: " + netSalary);
        System.out.println("Salary Status: " + salaryStatus);
    }
}