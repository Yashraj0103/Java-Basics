package kkquestions;
import java.util.*;
public class nos_operator {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.println("enter 2 nos.");
        int a = sc.nextInt();
        int b = sc.nextInt();
        String opr = sc.next();

        if(opr == "+"){
            System.out.println(a+b);
        }else if (opr == "-"){
            System.out.println(a-b);
        }else if(opr == "*"){
            System.out.println(a*b);
        }else if(opr=="/"){
            System.out.println(a/b);
        }else {
            System.out.println("Invalid");
        }
        sc.close();   
        }
    }
