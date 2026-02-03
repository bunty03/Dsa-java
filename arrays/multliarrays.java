
import java.util.Scanner;

public class multliarrays {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int mat1[][] = new int[3][3];
       

        for(int i = 0; i<mat1.length;i++){
            for(int j =0; j<mat1[i].length;j++){
                
                mat1[i][j] = input.nextInt();
               
                System.out.print(mat1[i][j] + " ");
            }
            System.out.println();
            
        }

    }
    
}
