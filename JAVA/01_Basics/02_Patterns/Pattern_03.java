/*
Print half pyramid pattern 
1
12
123
1234
12345
123456

*/

import java.util.*;

public class Pattern_03 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        System.out.println("rows");
        int n = sc.nextInt();
        
        //Outer Loop

        for(int i=1; i<=n; i++){ // i = line

            //Inner Loop
            for(int j=1; j<=i; j++){  // j = number 
                System.out.print(j);
            }
            System.out.println();
        }
        
        
    }
}