public class binarysearch2 { //Both ascending and descending order binary search
    public static void main(String[] args) {
        int[] arr = {90,87,65,53,44,30,20,11,6,0,-34,-67,-80};
        int target = -67;
        int ans = binary(arr,target); // passing arguments
        System.out.println(ans);
        
    }
    static int binary(int[] arr , int target){
        int start =0;
        int end = arr.length-1; // length or array
        
        boolean isAscending =  arr[start]< arr[end]; //boolean expression
               
        while(start<=end){
            int mid = start + (end-start)/2;
             if(target == arr[mid]){
                return mid;
            }
            if(isAscending){ //if boolean is ascending code follows this iterations
                 if(target>arr[mid]){
                start = mid+1;
            }
            else{
                end = mid-1;
            }
        }
        else{ // if boolean is descending order code follows this
            if(target<arr[mid]){
                start = mid+1;
            }
            else{
                end = mid-1;
            }
        }
           
        }
        return -1;
    }

}
