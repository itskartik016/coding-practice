/*
NUMBER CROWN

1        1
12      21
123    321
1234  4321
1234554321

*/


import java.util.*;

public class Pattern_13 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        System.out.println("rows");
        int n = sc.nextInt();
        
        // Outer loop
        for(int i=1; i<=n; i++){

            //Left number
            for(int j=1; j<=i; j++){
                System.out.print(j);
            }
        

            // spaces
            for (int j = 1; j <= 2 * (n - i); j++) {
                System.out.print(" ");
            }

            // Right number
            for (int j = i; j >= 1; j--) {
                System.out.print(j);
            }

            System.out.println();
        }
    }
}
