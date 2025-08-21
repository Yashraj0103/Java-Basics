import java.util.Scanner;

public class input_string {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        String a = sc.nextLine();
        System.out.println("hello" + " " + a);
        sc.close();
    }
}