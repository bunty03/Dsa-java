public class linearsearchelement {
    static boolean  linearSearch(int[] arr , int target){
        if(arr.length==0){
            return false;
        }
        
        for (int i = 0; i < arr.length; i++) {
            int element= arr[i];
            if( element== target){
                return true; 
            }
        }
        return false;
    }
    public static void main(String[] args) {
        int[] arr = {23,11,45,67,21,4,89,72};
        int target = 67;
        boolean ans = linearSearch(arr, target);
        System.out.println(ans);
    }
}
