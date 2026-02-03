

public class binarysearch {
    public static void main(String[] args) {
        int[]arr = {2,4,7,11,55,79,90}; // Array should be sorted first then only this problem works
        int target = 90;
        System.out.println(search(arr, target, 0, arr.length-1));
        }
    static int search(int[] arr , int target,int start , int end){ // start , end , target is passed in args because it goes through out the problem or array 
        if(start>end){
            return -1;
        }
        // mid is passed in the body of the function .
        int mid = start+(end-start)/2;
        if(arr[mid] == target){
            return mid;
        }

        if(arr[mid]>target){
            return search(arr, target, start, mid-1);
        }
        return search(arr, target, mid+1, end);
    }
}
