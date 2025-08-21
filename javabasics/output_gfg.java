public class output_gfg {
    public static void main(String[] args) {
        String name  = "Yash";
        int age = 20;
        System.out.printf("name = %s, age = %d\n", name , age);

        //floating point with decimal places

        double marks = 95.5483;
        System.out.printf("Marks = %.2f\n" , marks);

        //padding with spaces 
        //left aligned

        System.out.printf( "'%-10s'" , "Yash");

        //right aligned
        System.out.printf("'%10s'" , "Yash");

        //padding with zeros
        System.out.printf("%05d" , 5);
    }
}
