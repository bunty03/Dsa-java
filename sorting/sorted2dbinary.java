import java.util.Arrays;

public class sorted2dbinary {
    public static void main(String[] args) {
        int[][] matrix = {
            {2,5,7,9,11},
            {3,6,8,13,15},
            {4,10,12,17,19},
            {9,16,18,21,25}
        };
        System.out.println(Arrays.toString(findingTarget(matrix, 18)));
    }
    static int[] findingTarget(int[][] matrix , int target){
        int row =0;
        int column = matrix.length-1;
        while(row<matrix.length && column>0){
            if( matrix[row][column] == target){
                return new int[] { row , column};
            }else if ( matrix[row][column] > target){
                column -- ;
            }else{
                row ++;
            }
        }
        return new int[] {-1,-1};
    }
}
