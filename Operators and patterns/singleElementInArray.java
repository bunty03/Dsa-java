public class singleElementInArray {
    public static void main(String[] args) {
        int[] arr = {2,3,3,4,2,6,4,5,6}; // the restult is single element in the arry . every element have duplicate pair.
        System.out.println(ans(arr));
    }
    static int ans(int [] arr){
        int unique =0;
        for(int n : arr){
            unique ^= n;
        }
        return unique; // Returning the non duplicate number from array.

    }
}
