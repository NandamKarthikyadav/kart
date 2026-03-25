public class MaxElement {

    public static void main(String[] args) {
        int [] arr = {10,25,5,40,30};
        int max = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {

            if(arr[i] > max){
                max = arr[i];
            }
            
        }
        System.out.println("max element is :" + max);
    }
    
}
