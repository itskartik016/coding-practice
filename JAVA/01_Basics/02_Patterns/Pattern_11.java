/*
HALF DIAMOND 

*
**
***
****
*****
****
***
**
*

*/




import java.util.*;

public class Pattern_11 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        System.out.println("rows");
        int n = sc.nextInt();
        

        // First Half
        for(int i=1; i<=n; i++){       // Outer loop
            for(int j=1; j<=i; j++){   // stars 
                System.out.print("*");
            }
            System.out.println();
        }

        //Second Half 
        for(int i=1; i<=n-1; i++){
            for(int j=1; j<=n-i;j++){
                System.out.print("*");
            }
            System.out.println();
        }


        
    }
}