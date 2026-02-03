
import java.util.Arrays;
import java.util.Scanner;

public class arrayinput {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
    String arr[]=new String[7];
    for(int i = 0; i< arr.length; i++){
        
        arr[i]= input.next();
       
    }
    System.out.println(Arrays.toString(arr));

    }
    
    
}
