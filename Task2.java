import java.util.Scanner;

public class Task2 {

    static int calls = 0;

    static int maxArray(int[] arr, int n) {
        calls++;

        if (n == 1) {
            return arr[0];
        }

        int max = maxArray(arr, n - 1);

        if (arr[n - 1] > max) {
            return arr[n - 1];
        }

        return max;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int size = input.nextInt();

        if (size <= 0) {
            System.out.println("Array size must be positive.");
            return;
        }

        int[] arr = new int[size];

        System.out.println("Enter array elements:");

        for (int i = 0; i < size; i++) {
            arr[i] = input.nextInt();
        }

        calls = 0;

        int maximum = maxArray(arr, size);

        System.out.println("Maximum element: " + maximum);
        System.out.println("Calls: " + calls);
    }
}
