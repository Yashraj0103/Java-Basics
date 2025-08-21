import java.util.*;

public class logical_operators {
    public static void main(String[] args) {
        String usr = "Yash" , pwd = "Raj" ;
        Scanner sc = new Scanner (System.in);
        String id = sc.nextLine();
        String pass = sc.nextLine();

        // && (and operator) gives true if both the result is true
        // || (or operator) gives true if 1 result satisfies 
        if (usr.equals (id) || pwd.equals (pass)){
            System.out.println("welcome");
        } else {
            System.out.println("try again");
        }
        sc.close();
    }
}
