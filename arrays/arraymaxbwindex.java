public class arraymaxbwindex {
    public static void main(String[] args) {
        int[] arr ={4,66,73,24,91,35};
        System.out.println(maxRange(arr, 2,5));
    }

     static int maxRange(int[] arr,int start,int end) {
        int maxval = arr[start];
       
       for(int i =start;i<=end;i++){
            if(arr[i]>maxval){
                maxval = arr[i];
            }
       }
       return maxval;
    }
}
