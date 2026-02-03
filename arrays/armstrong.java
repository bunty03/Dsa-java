
import java.util.Scanner;

public class armstrong {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        System.out.println(isarmstrong(n));
    }
    static boolean isarmstrong(int n){
        if(n<0){
            return false;
        }
        int sum =0;
        int original = n;
        while(n>0){
            int rem = n%10;
             
           int remcube = rem*rem*rem;
            sum=sum+remcube;
            n = n/10;
           
        }
        if(sum==original){
            System.out.println("It is armstrong number");
            return  true;
        }
        System.out.println("It is not armstrong number");
        return false;



        
    }
   

   
}
