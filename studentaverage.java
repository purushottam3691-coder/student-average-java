import java.util.*;

public class StudentAverage {
    public static void main(String[] args) {
	System.out.println("Welcome to the Student Average Calculator! Program updated.");
        Scanner sc = new Scanner(System.in);
        Map<String, Double> students = new HashMap<>();

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine(); // to handle newline

        for (int i = 0; i < n; i++) {
            System.out.print("\nEnter name of student " + (i + 1) + ": ");
            String name = sc.nextLine();
            double total = 0;

            for (int j = 0; j < 3; j++) {
                System.out.print("Enter marks for subject " + (j + 1) + ": ");
                double mark = sc.nextDouble();
                total += mark;
            }
            sc.nextLine();

            double average = total / 3;
            students.put(name, average);
        }

        System.out.println("\nStudent Averages:");
        for (Map.Entry<String, Double> entry : students.entrySet()) {
            System.out.printf("%s: %.2f%n", entry.getKey(), entry.getValue());
        }

        String topper = Collections.max(students.entrySet(), Map.Entry.comparingByValue()).getKey();
        System.out.printf("\nTop student is %s with average %.2f%n", topper, students.get(topper));

        sc.close();
    }

}
