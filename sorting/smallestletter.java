public class smallestletter {
    static int smallest(char[] letters , char target){
        int start =0;
        int end = letters.length-1;
        while(start<=end){
            int mid = start+(end-start)/2;
            if(target<letters[mid]){
                end = mid-1;
            }else if(target>letters[mid]){
                start = mid+1;
            }else{
                return mid;
            }
        }
        return letters[start%letters.length];
    }
    public static void main(String[] args) {
        char[] letters ={ 'a','b','c','g','k','p','v'};
        char target = 'k';
        int ans = smallest(letters, target);
        System.out.println(ans);
    }
}
