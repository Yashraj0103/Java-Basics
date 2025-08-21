import java.util.Scanner;
public class ifques {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        if (n>0 && n%2==0){
            System.out.println("Positive even");
        }else if(n>0 && n%2!=0){
            System.out.println("Positive odd");
        }else if(n<0 && n%2==0){
            System.out.println("Negative even");
        }else if(n<0 && n%2!=0){
            System.out.println("Negative odd");
        }else{
            System.out.println("zero");
        }
    }
}
