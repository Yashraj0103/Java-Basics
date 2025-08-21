package loopquestions;

public class even_alphabets_index {
    public static void main(String[] args) {
        String a ="";
        String s = "yash";

        for(int i=0; i<s.length(); i++){
            if(i%2==0){
                a = a + s.charAt(i);

            }
        }
        System.out.println(a);

    }
}
