import java.util.Scanner;

public class FindMax {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Ask how many elements
        System.out.print("Enter the number of elements: ");
        int size = scanner.nextInt();

        // 2. Create the array
        int[] numbers = new int[size];

        // 3. Read each element one at a time
        for (int i = 0; i < size; i++) {
            System.out.print("Enter element at index " + i + ": ");
            numbers[i] = scanner.nextInt();
        }

        // 4. Find the maximum and where it sits
        int maxValue = numbers[0];
        int maxIndex = 0;

        for (int i = 1; i < size; i++) {
            if (numbers[i] > maxValue) {
                maxValue = numbers[i];
                maxIndex = i;
            }
        }

        // 5. Display results clearly
        System.out.println();
        System.out.println("======= RESULTS =======");
        System.out.println("Maximum value : " + maxValue);
        System.out.println("Found at index: " + maxIndex);
        System.out.println("=======================");

        scanner.close();
    }
}