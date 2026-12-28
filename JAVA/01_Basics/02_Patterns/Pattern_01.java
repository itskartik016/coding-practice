/*
Print (Solid)Square/Rectangle Pattern

*****
*****
*****
*****

*/

import java.util.*;

public class Pattern_01 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Rows:");
        int n = sc.nextInt(); 

        System.out.println("Columns:");
        int m = sc.nextInt(); 
        
        //Outer loop ( no of rows/lines)
        for( int i=1; i<=n; i++){
        
        // Inner Loop ( no of columns/times)
        for( int j=1; j<=m; j++){
            System.out.print("*");
        }
        System.out.println();
    }
    }



    
}
