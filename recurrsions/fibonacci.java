public class fibonacci {
    public static void main(String[] args) {
        System.out.println(fibonacciNumber(9));
    
    }
    static int  fibonacciNumber(int n){
        if( n <2){
            return n;
        }else{
            return fibonacciNumber(n-1)+fibonacciNumber(n-2);
        }
    }
}
