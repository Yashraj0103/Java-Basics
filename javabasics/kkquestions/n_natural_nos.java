package kkquestions;
import java.util.*;
public class n_natural_nos{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a no.");
        int n = sc.nextInt();

        if(n < 0){
            System.out.println("invalid input");
            return;
        } 
        System.out.println(n * (n+1)/2);
        sc.close();
    }

}