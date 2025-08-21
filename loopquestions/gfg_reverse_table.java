package loopquestions;

import java.util.*;
public class gfg_reverse_table {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter a no.");
        int n = sc.nextInt();

        //from while loop

        // int a = n*10;
        // while(a>=n){
        //     System.out.print(a + " ");
        //     a = a-n;
        // }

        // from for loop

        for(int a = n*10; a>=n; a= a-n){
            System.out.print(a + " ");
        }
    }
}
