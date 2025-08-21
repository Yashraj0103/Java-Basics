package kkquestions;
import java.util.*;

public class simple_interest {
    public static void main(String[] args) {
        
    Scanner sc = new Scanner(System.in);
    System.out.println("enter p");
    int p = sc.nextInt();
    System.out.println("enter r");
    int r = sc.nextInt();
    System.out.println("enter t");
    int t = sc.nextInt();

    //int SI = (p*r*t)/100;

    System.out.println("Simple interest:" + (p*r*t)/100);
    sc.close();
    }
}
