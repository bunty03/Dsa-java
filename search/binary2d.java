
import java.util.Arrays;

public class binary2d {
    public static void main(String[] args) {
        int[][] matrix = {
            {2,4,5,7,8},
            {4,3,5,1},
            {4,8,9,4,1}
        };
        System.out.println(Arrays.toString(elementFound(matrix, 9)));
    }
    static int[] elementFound(int[][] matrix,int target){
        for (int row = 0; row<13 ; row++) {
            for (int column = 0; column < 13; column++) {
                if(matrix[row][column]==target){
                    return new int[] {row , column};
                }
            }
        }
        return new int[] {-1,-1};
    }
}
