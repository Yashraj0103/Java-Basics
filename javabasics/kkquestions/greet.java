package kkquestions;

import java.util.*;
public class greet {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a name");
        String n = sc.nextLine();

        System.out.println("hello" +" "+ n);
        sc.close();
    }
}
