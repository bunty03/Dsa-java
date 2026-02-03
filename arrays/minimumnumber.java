public class minimumnumber {
    static int findMin(int[] arr){
         int ans = arr[0];
        for (int i = 1; i < arr.length; i++) {
           
            if(arr[i]<ans){
                ans = arr[i];
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int[] arr = {12,4,21,34,-5,55,63,70};
        System.out.println(findMin(arr));
    }
}
