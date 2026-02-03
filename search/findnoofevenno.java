public class findnoofevenno {
    public static void main(String[] args) {
        int[] nums = {23,14,6789,312,5,66,-45};
        System.out.println(findnumbers(nums));
        
    }
    static int findnumbers(int[] nums){
        int count=0;
        for(int num : nums){
            if(even(num)){
                count++;
            }
        }
        return count;
    }



    static boolean even(int num){
        int noofdigits=digits(num);
       return  noofdigits%2==0;
    }
    static int digits(int num){
        if(num < 0){
            num = num*-1;
        }
        if(num ==0){
            return 1;
        }


        int count =0;
        while(num>0){
            count++;
            num=num/10;
        }
        return count;
    }
}
