/*
INVERTED PYRAMID

* * * * * *
 * * * * *
  * * * *
   * * *
    * *
     *


*/


import java.util.*;

public class Pattern_09 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        System.out.println("rows");
        int n = sc.nextInt();
        
        //Outerloop
        for(int i=1; i<=n; i++){
            
            // Spaces 
            for(int j=1; j<=i-1; j++){
                System.out.print(" ");
            }

            for(int j=1; j<=n-i; j++){
                System.out.print("*"+" ");
            }
            System.out.println();
        }
        
    }
}