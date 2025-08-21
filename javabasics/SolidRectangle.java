public class SolidRectangle {
    public static void main(String[] args) {
        int rows = 4;
        int cols = 5;

        for (int i = 1; i <= rows; i++) {          // outer loop for rows
            for (int j = 1; j <= cols; j++) {      // inner loop for columns
                System.out.print("*");
            }
            System.out.println(); // move to the next line after each row
        }
    }

}
