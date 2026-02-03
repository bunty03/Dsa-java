
import java.util.Arrays;

public class bubblesort {
    public static void main(String[] args) {
        int[] arr = { 3,5,7,-5,-67,2,1,99};
        sorting(arr);
        System.out.println(Arrays.toString(arr));
        
    }
    static void sorting(int[] arr){
       
        for (int i = 0; i < arr.length; i++) {
            for (int j = 1; j < arr.length -i ; j++) {
            while(arr[j]<arr[j-1]){
            int temp = arr[j];
            arr[j]= arr[j-1];
            arr[j-1]= temp;
            }
        }
       
        }
    }
   
}
