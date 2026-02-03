
import java.util.Scanner;

public class temperature{
    public static void main(String[] args) {
        System.out.println("Enter celcius");
        Scanner input = new Scanner(System.in);
        float Ftemp = input.nextFloat();
        float Ctemp = (Ftemp*9/5)+32;
        System.out.println(Ctemp + "F");


    }
}