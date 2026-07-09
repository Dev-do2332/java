public class pattern {
    public static void main(String[] args) {
        int n = 4; 
        int space=n-1;
        for(int i=0; i<n; i++) {
            for(int j=1; j<=space; j++) {
                System.out.print( " ");
            }
           for(int j=0; j<=i*2; j++) {
            System.out.print("*");
                
            }
            space--;
            System.out.println();
        }
}
}
