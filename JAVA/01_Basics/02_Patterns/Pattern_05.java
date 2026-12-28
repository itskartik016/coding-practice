/*
Print Character Pattern 

A
BC 
DEF
GHIJ
KLMNO

*/



import java.util.*;

public class Pattern_05 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        System.out.println("rows");
        int n = sc.nextInt();

        char Ch = 'A';
       
        
        //Outerloop
        for(int i=1; i<=n; i++){

            //Innerloop
            for( int j=1; j<=i; j++){
                System.out.print(Ch);
                Ch++;  // Updates characters after each line
            }

            System.out.println();
        }

        
        
    }
}