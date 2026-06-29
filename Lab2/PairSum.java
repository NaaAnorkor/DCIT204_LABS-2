import java.util.Scanner;

public class PairSum {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Array size
        System.out.print("Enter the number of elements: ");
        int size = scanner.nextInt();

        // 2. Fill the array
        int[] numbers = new int[size];
        for (int i = 0; i < size; i++) {
            System.out.print("Enter element at index " + i + ": ");
            numbers[i] = scanner.nextInt();
        }

        // 3. Target sum
        System.out.print("Enter the target sum: ");
        int target = scanner.nextInt();

        // 4. Brute-force search with nested loops
        boolean found = false;

        for (int i = 0; i < size; i++) {
            for (int j = i + 1; j < size; j++) {
                if (numbers[i] + numbers[j] == target) {
                    System.out.println();
                    System.out.println("======= PAIR FOUND =======");
                    System.out.println("Indices : " + i + " and " + j);
                    System.out.println("Values  : " + numbers[i] + " and " + numbers[j]);
                    System.out.println("Equation: " + numbers[i] + " + " + numbers[j] + " = " + target);
                    System.out.println("==========================");
                    found = true;
                    break;          // stop the inner loop
                }
            }
            if (found) break;        // stop the outer loop too
        }

        // 5. No pair message
        if (!found) {
            System.out.println();
            System.out.println("No pair found that adds up to " + target + ".");
        }

        scanner.close();
    }
}