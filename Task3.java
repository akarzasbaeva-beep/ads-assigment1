import java.util.Scanner;

public class Task3 {

    static int naiveCalls = 0;
    static int fastCalls = 0;

    // Naive recursive method
    static long naivePower(long a, int n, long m) {
        naiveCalls++;

        if (n == 0) {
            return 1;
        }

        return (a * naivePower(a, n - 1, m)) % m;
    }

    // Fast recursive method
    static long fastPower(long a, int n, long m) {
        fastCalls++;

        if (n == 0) {
            return 1;
        }

        long half = fastPower(a, n / 2, m);

        if (n % 2 == 0) {
            return (half * half) % m;
        }

        return (a * half * half) % m;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter exponent x: ");
        int x = input.nextInt();

        naiveCalls = 0;
        long result1 = naivePower(3, x, 1000);

        fastCalls = 0;
        long result2 = fastPower(3, x, 1000);

        System.out.println("Naive result: " + result1);
        System.out.println("Naive calls: " + naiveCalls);

        System.out.println("Fast result: " + result2);
        System.out.println("Fast calls: " + fastCalls);

        System.out.println("\nCall comparison:");

        int[] values = {10, 100, 1000};

        for (int n : values) {
            naiveCalls = 0;
            naivePower(3, n, 1000);

            fastCalls = 0;
            fastPower(3, n, 1000);

            System.out.println("n = " + n);
            System.out.println("Naive calls: " + naiveCalls);
            System.out.println("Fast calls: " + fastCalls);
        }
    }
}
