
import java.lang.annotation.Target;

public class linearsearch {
    static int linearSearch(int[] arr , int target){
        if(arr.length == 0){
            return -1;
        }
        for(int index=0;index<arr.length;index++){
            int element = arr[index];
            if(element == target){
                return index;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int[] arr = {23,45,78,12,89,4,6,34};
       int target= 12;
        int ans = linearSearch(arr, target);
        System.out.println(ans);
    }
}
