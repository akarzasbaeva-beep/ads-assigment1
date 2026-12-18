public class Task4 {

    static int calls = 0;

    static int sequence(int n, int p, int q) {
        calls++;

        if (n == 0) {
            return p;
        }

        if (n == 1) {
            return q;
        }

        return sequence(n - 1, p, q)
                + sequence(n - 2, p, q);
    }

    public static void main(String[] args) {

        int[] values = {5, 10, 15, 20};

        System.out.println("First sequence (p = 0, q = 1):");

        for (int n : values) {
            calls = 0;
            int result = sequence(n, 0, 1);

            System.out.println("G(" + n + ") = " + result);
            System.out.println("Calls: " + calls);
        }

        System.out.println("\nSecond sequence (p = 2, q = 5):");

        for (int n : values) {
            calls = 0;
            int result = sequence(n, 2, 5);

            System.out.println("G(" + n + ") = " + result);
            System.out.println("Calls: " + calls);
        }
    }
}
