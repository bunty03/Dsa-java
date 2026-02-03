import java.util.Arrays;

public class stringaddition {
    public static void main(String[] args) {
        String name1 = "2";
        String name2 = "5";
        int number1 = Integer.parseInt(name1);
        int number2 = Integer.parseInt(name2);
        int product = number1*number2;
        String convertedString = String.valueOf(product);

        
       System.out.println(convertedString); 
    }
    
}