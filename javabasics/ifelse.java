import java.util.*;
public class ifelse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int a = sc.nextInt();
        int b = sc.nextInt();
        
        // odd even
       /*  if (num % 2 == 0) {
            System.out.println("even");
        } else{
            System.out.println("odd");
        }*/

        //3 condition
        if (a==b) {
            System.out.println("equal");
        } else {
            if (a > b) {
                System.out.println("a is greater");

            } else {
                System.out.println("a is lesser");
                sc.close();
            }
            
        }
    }
    
}
