public class SquareNumberPattern {
    public static void main(String[] args) {
        int n = 5;
        int num = 1;

        for (int i = 0; i < n; i++) {

            if (i % 2 == 0) {   
                for (int j = 0; j < n; j++) {
                    System.out.print((num + j) + " ");
                }
            } else {           
                for (int j = n - 1; j >= 0; j--) {
                    System.out.print((num + j) + " ");
                }
            }

            num += n;
            System.out.println();
        }
    }
}