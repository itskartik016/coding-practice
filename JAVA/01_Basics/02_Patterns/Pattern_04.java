/*
1
22
333
4444
55555
666666
7777777
88888888
999999999

*/

import java.util.*;

public class Pattern_04{
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        System.out.println("rows");
        int n = sc.nextInt();
        
        // Outer loop
        for(int i=1; i<=n; i++){ // i = line

            //Inner Loop
            for(int j=1; j<=i; j++){  // j = number 
                System.out.print(i);
            }
            System.out.println();
        }
        
        
    }
}