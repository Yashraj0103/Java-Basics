package kkquestions;
import java.util.*;
public class test {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number");
        int a = sc.nextInt();

        if(a > 0){
            System.out.println("number is positive");
        } else {
            System.out.println("number is negative");
        }
        sc.close();
    }
}
