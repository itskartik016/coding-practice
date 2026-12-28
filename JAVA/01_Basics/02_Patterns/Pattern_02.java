/*
print right angled triangle

*
**
***
****
*****
******

*/

import java.util.*;

public class Pattern_02 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
     
        System.out.println("rows");
        int n = sc.nextInt();

        // Outerloop
        for(int i=1; i<=n; i++){
            
            // Inner Loop
            for( int j=1; j<=i; j++){
                System.out.print("*");
            }

            System.out.println();
        }
        

    }
}
