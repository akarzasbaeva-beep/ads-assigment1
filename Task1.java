import java.util.Scanner;

public class Task1 {

    static int calls = 0;

    static int sumDigits(int n, int b) {
        calls++;

        if (n == 0) {
            return 0;
        }

        return n % b + sumDigits(n / b, b);
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter your number: ");
        int x = input.nextInt();

        calls = 0;
        int result10 = sumDigits(x, 10);

        System.out.println("Base 10 sum: " + result10);
        System.out.println("Calls: " + calls);

        calls = 0;
        int result2 = sumDigits(x, 2);

        System.out.println("Base 2 sum: " + result2);
        System.out.println("Calls: " + calls);
    }
}