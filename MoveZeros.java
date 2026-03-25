public class MoveZeros {
    public static void main(String[] args) {
        int[] arr = {0,1,2,0,3,1,0};
        int index = 0;

        for(int num : arr){
            if(num !=0){
                arr[index++] = num;
            }
        }
        while(index < arr.length){
            arr[index++] = 0;
        }
        for(int num : arr){
            System.out.print(num + " ");
        }
    }
}
