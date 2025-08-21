package loopquestions;
import java.util.*;

public class GFG_decreasing_order {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("enter the no.");
        int n =sc.nextInt();

        while(n>=0){
            System.out.print(n + " ");
            n--;
        }
    }
}
