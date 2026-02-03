
import java.util.Arrays;

public class selectionsort {
    public static void main(String[] args) {
        int[] arr = { 4,5,1,8,3,-7};
        selection(arr);
        System.out.println(Arrays.toString(arr));
    }
    //we have 3 cases here :
    //1) findind the highest index
    //2)swaping the highest index with last element
    static int findMaxIndex(int[] arr , int start , int end){  //step 1) finding the max index
        int max = start;
        for(int i = start; i <= end; i++){
            if(arr[max]<arr[i]){
                max =i;
            }
        }
        return max;
    }
  
    static void selection(int[] arr ){
        for(int i =0;i<arr.length ; i++){
            int last = arr.length-i-1;
       int maxIndex = findMaxIndex(arr, 0, last);
        swap( arr,maxIndex,last);
        }
    }
      static void swap(int[] arr , int first, int second){  //step 2) swaping the last and max index;
        int temp = arr[first];
        arr[first] = arr[second];
        arr[second]= temp;
    }

}
