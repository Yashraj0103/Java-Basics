import java.util.*;

public class array_input {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the no.of elements:");
        int n = sc.nextInt();
        int[] arr = new int[n];

        for(int i: arr){
            System.out.println(i);
        }
        }
}
