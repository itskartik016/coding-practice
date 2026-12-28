/*
DIAMOND

    *
   * *
  * * *
 * * * *
* * * * *
 * * * *
  * * *
   * *
    *

*/

import java.util.*;

public class Pattern_10 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        System.out.println("rows");
        int n = sc.nextInt();
        
        // Upper Half (Pyramid)
        for (int i = 1; i <= n; i++) {
            
            // Leading spaces: n - i
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            
            // Stars: i
            for (int j = 1; j <= i; j++) {
                System.out.print("*"+" ");
            }
            System.out.println();
        }
        
        // Lower Half (Inverted Pyramid of n - 1 rows)
        for (int i = 1; i <= n - 1; i++) {
            
            // Leading spaces: i
            for (int j = 1; j <= i; j++) {
                System.out.print(" ");
            }
            
            // Stars: n - i
            for (int j = 1; j <= n - i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        
    }
}