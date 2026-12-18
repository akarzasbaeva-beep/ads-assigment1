public class Task6 {

    static int calls = 0;

    static void hanoi(int n, char from, char to, char aux) {
        calls++;

        if (n == 1) {
            System.out.println("Move disk 1 from " + from + " to " + to);
            return;
        }

        hanoi(n - 1, from, aux, to);

        System.out.println("Move disk " + n + " from " + from + " to " + to);

        hanoi(n - 1, aux, to, from);
    }

    public static void main(String[] args) {

        for (int n = 1; n <= 6; n++) {
            calls = 0;

            System.out.println("\nNumber of disks: " + n);

            hanoi(n, 'A', 'C', 'B');

            System.out.println("Recursive calls: " + calls);
            System.out.println("Total moves: " + ((int) Math.pow(2, n) - 1));
        }
    }
}
