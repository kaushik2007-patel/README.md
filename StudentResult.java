import java.util.Scanner;

public class StudentResult {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        int m1 = getMarks(sc);
        int m2 = getMarks(sc);
        int m3 = getMarks(sc);

        int total = m1 + m2 + m3;
        double percentage = total / 3.0;

        String result = (percentage >= 40) ? "PASS" : "FAIL";

        System.out.println("\n--- RESULT ---");
        System.out.println("Name: " + name);
        System.out.println("Total: " + total);
        System.out.println("Percentage: " + percentage);
        System.out.println("Result: " + result);
    }

    public static int getMarks(Scanner sc) {
        while (true) {
            System.out.print("Enter marks: ");
            if (sc.hasNextInt()) {
                return sc.nextInt();
            } else {
                System.out.println("❌ Please enter numbers only!");
                sc.next(); // wrong input remove
            }
        }
    }
}
