class Solution {
    public static void main (String[]yash) {
        // code here
        int[] numbers = {54, 43, 2, 1, 5};
        int k =6;
        int count =0;
        
        for(int i=0; i<numbers.length; i++){
            if(numbers[i]<k){
                count++;
                
            }
        }
        
        System.out.println(count);
    }
}
