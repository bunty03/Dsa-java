
import java.util.Scanner;

public  class  isprime {
    public static void main(String[] args) {
        System.out.println("enter a number");
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        System.out.println(isprime(n));
    }
    static boolean isprime(int n){
        if(n<=1){
         return  true;
        }
        int c =2;
        while(c*c<=n){
            if(n%c==0){
              return false;
            }
            c++;
        
        }
      
       return  true;
    }
}