public class binarysearch {
    public static void main(String[] args) {
        int[] arr = {78,70,65,63,57,50,43,26,11,8,4,-56};
        int target= 78;
        int ans = binary(arr, target);
        System.out.println(ans);
        
    }
    static int binary(int[] arr , int target){
        int start =0;
        int end = arr.length;

        while(start<=end){
            int mid = start + (end-start)/2;
            if(target>arr[mid]){
                end = mid-1;
            }
            else if(target<arr[mid]){
                start = mid+1;
            }
            else{
                return mid;
            }
   
        }
        return -1;
    }
}
