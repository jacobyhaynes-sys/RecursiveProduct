import java.util.Scanner;

public class RecursiveProduct {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] numbers = new int[5];

        System.out.println("Recursive Product Calculator");
        System.out.println("----------------------------");

        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            numbers[i] = input.nextInt();
        }

        System.out.println("The product of the numbers is: " +
                calculateProduct(numbers, 0));

        input.close();
    }

    public static int calculateProduct(int[] numbers, int index) {
        // Base case
        if (index == numbers.length) {
            return 1;
        }
        // Recursive case
        return numbers[index] * calculateProduct(numbers, index + 1);
    }
}
