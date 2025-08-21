import java.util.Scanner;

public class scanner_input {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();
        System.out.println("You entered: " + s);

        int x = sc.nextInt();
        System.out.println("You entered the number: " + x);

        float f = sc.nextFloat();
        System.out.println("You entered the float: " + f);

        sc.close();

}

}
