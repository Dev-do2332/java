public class mberPattern {
    public static void main(String[] args) {
        int n = 4;

        for (int i = 0; i < n; i++) {

            // Print spaces
            for (int j = 1; j <= n - i - 1; j++) {
                System.out.print(" ");
            }

            int p = 1;   // Reset for every row

            // Print numbers
            for (int j = 0; j <= 2 * i; j++) {
                System.out.print(p);

                if (j < i) {
                    p++;
                } else {
                    p--;
                }
            }

            // Move to next line
            System.out.println();
        }
    }
}