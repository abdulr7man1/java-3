public class StudentResultAnalyzer {

    public static void main(String[] args) {

        String studentName = "Ali";

        int math = 50;
        int science = 41;
        int english = 50;
        int computer = 50;
        int history = 50;



        if (validateMarks(math, science, english, computer, history)) {

            int total = calculateTotal(math, science, english, computer, history);

            double average = calculateAverage(total, 5);

            String grade = calculateGrade(average);

            String performance = checkPerformance(grade);

            displayReport(studentName, math, science, english, computer, history,
                    total, average, grade, performance);

        } else {

            System.out.println("Invalid marks. Please check the student grades.");

        }
    }

    public static boolean validateMarks(int math, int science, int english, int computer, int history) {

        return math >= 0 && math <= 100 &&
                science >= 0 && science <= 100 &&
                english >= 0 && english <= 100 &&
                computer >= 0 && computer <= 100 &&
                history >= 0 && history <= 100;
    }

    public static int calculateTotal(int math, int science, int english, int computer, int history) {

        return math + science + english + computer + history;
    }

    public static double calculateAverage(int total, int numberOfSubjects) {

        return (double) total / numberOfSubjects;
    }

    public static String calculateGrade(double average) {

        if (average >= 90) {
            return "A";
        } else if (average >= 80) {
            return "B";
        } else if (average >= 70) {
            return "C";
        } else if (average >= 60) {
            return "D";
        } else {
            return "F";
        }
    }

    public static String checkPerformance(String grade) {

        switch (grade) {
            case "A":
                return "Excellent";
            case "B":
                return "Very Good";
            case "C":
                return "Good";
            case "D":
                return "Pass";
            default:
                return "Fail";
        }
    }

    public static void displayReport(String studentName,
                                     int math,
                                     int science,
                                     int english,
                                     int computer,
                                     int history,
                                     int total,
                                     double average,
                                     String grade,
                                     String performance) {

        System.out.println("Student Name: " + studentName);
        System.out.println("Math: " + math);
        System.out.println("Science: " + science);
        System.out.println("English: " + english);
        System.out.println("Computer: " + computer);
        System.out.println("History: " + history);
        System.out.println("Total Marks: " + total);
        System.out.println("Average Mark: " + average);
        System.out.println("Final Grade: " + grade);
        System.out.println("Performance Status: " + performance);
    }
}