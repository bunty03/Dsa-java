
import java.util.Arrays;
import java.util.Scanner;

public class arrayswap {
    public static void main(String[] args) {
        int arr[] = { 2,5,77,85,63,3};
       // Scanner input = new Scanner(System.in);
       // arr[4] = input.nextInt();
        swap(arr, 1, 5);
        System.out.println(Arrays.toString(arr));

    }
     static void  swap( int[] arr , int index1,int index2){
        int temp = arr[index1];
        arr[index1] = arr[index2];
        arr[index2] = temp;
    }
}
