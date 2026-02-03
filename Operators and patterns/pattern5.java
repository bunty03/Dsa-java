public class pattern5 {
/*
                       *
                       * *
                       * * *
                       * * * *
                       * * * * *
                       * * * *
                       * * *
                       * *
                       *                              
*/
                public static void main(String[] args) {
                    pattern(5);
                }
                static void pattern(int n){
                    for(int row =0;row<=n*2;row++){
                        int totalColsInRow = row > n ? n*2-row  : row;  //writing a formulae and inserting into col for loop;
                        for(int col = 0;col<totalColsInRow;col++){
                            System.out.print("* ");
                        }
                        System.out.println();
                    }
                }
}
