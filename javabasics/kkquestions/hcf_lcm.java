package kkquestions;
import java.util.*;
public class hcf_lcm {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter 2 no.");
        int a = sc.nextInt();
        int b = sc.nextInt();

        int n1 = a;
        int n2 = b;
        int r  = 0;
        int hcf = 0;
        int lcm = 0;

        while(n2 != 0) {
            r = n2;
            n2 = n1%n2;
            n1 = r;
            
        }
        hcf = r;
        lcm = (a+b) / hcf;
        System.out.println("Hcf is"+ hcf + "," + "lcm is:"+ lcm);

        
        sc.close();

        
    }
}
