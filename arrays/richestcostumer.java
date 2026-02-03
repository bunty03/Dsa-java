
import java.util.Arrays;
import java.util.concurrent.ForkJoinPool;

public class richestcostumer {
    public static void main(String[] args) {
        int[][] accounts = {
            {2,4,5,6},
            {2,3,4}
        };
        System.out.println(Arrays.toString(accounts));
    }
    public int maxwealth(int[][] accounts ){
        int ans = Integer.MIN_VALUE;
        for (int i = 0; i < accounts.length; i++) {
            int rowsum =0;
            for (int j = 0; j <accounts[i].length; j++) {
                rowsum += accounts[i][j];
            }
            if(rowsum>ans){
                ans = rowsum;
            }
        }
        return ans;
    }
}
