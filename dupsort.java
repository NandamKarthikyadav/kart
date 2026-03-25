
import java.util.Arrays;

public class dupsort {

    public static void main(String[] args) {
        int[] arr = {1,2,3,2,4,5,1};
        Arrays.sort(arr);
       

        System.out.println("Duplicate elements are:");

        for (int i = 0; i < arr.length; i++) {

            if(arr[i]== arr[i+1]){
                System.out.println(arr[i]);
            }
            
        }
    }
    
}
