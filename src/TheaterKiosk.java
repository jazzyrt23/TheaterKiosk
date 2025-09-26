import java.util.Scanner;

public class TheaterKiosk {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Prompt user for age
        System.out.print("Enter your age: ");
        int age = scanner.nextInt();

        // Check if age is 21 or older
        if (age >= 21) {
            System.out.println("You get a wrist band.");
        }

        // No output if under 21
    }
}
