
import java.util.*;
public class reverse_array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the length of an array");
        int a = sc.nextInt();

        int[] arr = new int[a];
        System.out.println("enter the elements in the array;");
        for(int i =0; i<a; i++){
            arr[i]=sc.nextInt();
        }
        int start = 0;
        int end = a-1;
        while(start<end){
            int temp = arr[start];
            arr[start]=arr[end] ;
            arr[end] = temp;
            start++;
            end--;
        }
        System.out.print (Arrays.toString(arr));
    }
}
