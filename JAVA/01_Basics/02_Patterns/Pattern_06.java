/*
Print inverted half pyramid

******
*****
****
***
**
*

*/

import java.util.*;

public class Pattern_06 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        System.out.println("rows");
        int n = sc.nextInt();
        

        
        //Outer Loop
        for(int i=1; i<=n; i++){

            //Inner Loop
            for(int j=1; j <= n-i+1; j++){
                System.out.print("*");
            }

            System.out.println();
        }
        
        


        // Alternate Way ( Counting rows from n to 1 )
        
        // for( int i=n; i>=1; i--){
        //     for( int j=1; j<=i; j++){
        //         System.out.print("*");
        //     }
        //     System.out.println();
        // }


    }
}