public class peakmountain {
    public static int peakmountainArray(int[] arr){
        int start =0;
        int end = arr.length-1;
        while(start<end){
            int mid = start + (end-start)/2;
            if(arr[mid]>arr[mid+1]){
                end = mid;
            }else{
                start = mid+1;
            }
        }
        return start;
    }
    public static void main(String[] args) {
        int[] arr = { 2,54,6,94,98};
        int ans = peakmountainArray(arr);
        System.out.println(ans);
    }
}
