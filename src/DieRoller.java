import java.util.Random;
import java.util.Scanner;

public class DieRoller {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rnd = new Random();

        boolean again;
        do {
            int rollNum = 1;
            System.out.printf("%-6s%-12s%-12s%-12s%-12s%n", "Roll", "Die1", "Die2", "Die3", "Sum");
            System.out.println("----------------------------------------------------------");

            while (true) {
                int d1 = rnd.nextInt(6) + 1;
                int d2 = rnd.nextInt(6) + 1;
                int d3 = rnd.nextInt(6) + 1;
                int sum = d1 + d2 + d3;

                System.out.printf("%-6d%-12d%-12d%-12d%-12d%n", rollNum, d1, d2, d3, sum);

                if (d1 == d2 && d2 == d3) {
                    break; // triple rolled
                }
                rollNum++;
            }

            System.out.print("Triple! Roll again? (Y/N): ");
            again = sc.nextLine().trim().equalsIgnoreCase("Y");
            System.out.println();
        } while (again);

        System.out.println("Goodbye!");
        sc.close();
    }
}
