
import java.util.Scanner;

public class switching {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int num1 = input.nextInt();
        int num2 = input.nextInt();
        char ch =  input.next().charAt(0);
        switch(ch){
            case '+' ->  System.out.println(num1+num2);
            case '-' ->    System.out.println(num1-num2);
            case '*' ->    System.out.println(num1*num2);
            case '/' ->    System.out.println(num1/num2);
            case '%' ->    System.out.println(num1%num2);
            default  ->System.out.println("invalid");
            
        }
     
    }
}
