import java.util.Scanner;

public class reverse {
    public static void main(String[] args) {
     Scanner input = new Scanner(System.in);
     int n = input.nextInt();
        int ans = 0;
        while(n>0){
            int rem = n%10; //gives remainder
            n = n/10; //gives quotient
            ans = ans*10 + rem; //process of reversing number
        }
        
        System.out.println(ans);
    }
}
