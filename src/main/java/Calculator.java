import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean keepRunning = true;

        while (keepRunning) {
            // Console UI Design
            System.out.println("\n==============================================");
            System.out.println("      🚀 DEVOPS MASTER CALCULATOR BY ASIM 🚀    ");
            System.out.println("================================================");
            System.out.println("  [1] Addition (+)");
            System.out.println("  [2] Subtraction (-)");
            System.out.println("  [3] Exit");
            System.out.println("----------------------------------------");
            System.out.print("👉 Select an option (1-3): ");

            int choice = scanner.nextInt();

            if (choice == 3) {
                System.out.println("\n👋 Exiting... Thank you for using DevOps Calculator!");
                break;
            }

            System.out.print("👉 Enter first number: ");
            int num1 = scanner.nextInt();
            System.out.print("👉 Enter second number: ");
            int num2 = scanner.nextInt();

            System.out.println("----------------------------------------");
            if (choice == 1) {
                System.out.println("✨ RESULT: " + num1 + " + " + num2 + " = " + add(num1, num2));
            } else if (choice == 2) {
                System.out.println("✨ RESULT: " + num1 + " - " + num2 + " = " + subtract(num1, num2));
            } else {
                System.out.println("❌ Invalid Option!");
            }
            System.out.println("========================================\n");
        }
        scanner.close();
    }

    // DevOps Best Practice: Logic ko main() se alag rakho taaki TestNG aaram se test kar sake!
    public static int add(int a, int b) { return a + b; }
    public static int subtract(int a, int b) { return a - b; }
}
