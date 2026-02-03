
import java.util.Arrays;

public class arraysearch{
    public static void main(String[] args) {
        int[][] arr={
            {2,11,3},
            {33,4,8,21},
            {45,5,2},
            {3,10}
        };
        int target = 10;
        int[] ans = search(arr,target);
        System.out.println(Arrays.toString(ans));
    }
    static int[] search(int[][] arr , int target){
                for (int i = 0; i < arr.length; i++) {
                    for (int j = 0; j < arr[i].length; j++) {
                        if(arr[i][j]==target);{
                        return new int[]{i,j};
                        }
                    }
                }
                return new int[]{-1,-1};
    }
}