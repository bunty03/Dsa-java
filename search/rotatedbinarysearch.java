public class rotatedbinarysearch {

     public static void main(String[] args) {
        int[] arr = {4,5,6,7,0,1,2};
        int target = 0;
        System.out.println(search(arr, target));
    }
    static int search(int[] nums , int target){
        int pivot = RBS(nums);
        //in this we have 3 cases 
        //case1 :
         if (pivot ==-1){
            return binarysearch(nums, target, 0, nums.length-1);
         }
         if(nums[pivot]==target){
            return pivot;
         }
         if(target>=nums[0]){
            return binarysearch(nums, target, 0, pivot-1);
         }
         return  binarysearch(nums, target, pivot+1, nums.length-1);
    }

    static int RBS(int[] arr){
        int start =0;
        int end= arr.length-1;
        while(start<=end){
            int mid = start+(end-start)/2;
            //Here we have 4 cases.
            //case 1:
            if(mid<start && arr[mid]>arr[mid+1]){
                return mid;
            }else if(mid>start && arr[mid]<arr[mid-1]){ //case 2:
                return mid-1;
            }else if(arr[mid]<=arr[start]){ //case 3:
                end = mid-1;
            }else{          //case 4:
                start = mid+1;
            }
        }
        return -1;
    }
    static int binarysearch(int[] arr ,int target, int start, int end){
        while(start<=end){
            int mid = start+(end-start)/2;
            if(target<arr[mid]){
                end = mid-1;
            }else if(target>arr[mid]) {
            start = mid+1;
            }else{
                return mid;
            }
        }
        return -1;
    }
   

}

