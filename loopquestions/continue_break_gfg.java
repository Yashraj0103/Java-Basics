package loopquestions;

public class continue_break_gfg {
    public static void main(String[] args) {
        for(int i=0; i<3; i++){
            System.out.println("before" + i);
            if(i==2)
            continue;  //skips when i==2
            System.out.println("after" + i);
        }
    }
}
