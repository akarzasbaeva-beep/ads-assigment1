import java.util.Scanner;

public class Task7 {

    static int calls = 0;

    static void generate(String current, int n) {
        calls++;

        if (current.length() == n) {
            System.out.println(current);
            return;
        }

        generate(current + "a", n);

        if (current.isEmpty() || current.charAt(current.length() - 1) != 'b') {
            generate(current + "b", n);
        }
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter string length: ");
        int n = input.nextInt();

        calls = 0;

        System.out.println("Valid strings:");
        generate("", n);

        System.out.println("Recursive calls: " + calls);
    }
}
