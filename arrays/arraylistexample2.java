
import java.util.ArrayList;
import java.util.Scanner;

public class arraylistexample2 {
    public static void main(String[] args) {
        ArrayList<Integer>list = new ArrayList<>(5);
        Scanner input = new Scanner(System.in);
        for(int i =0;i<5;i++){
            list.add(input.nextInt());  
        }
        
       System.out.println(list.get(3));
       System.out.println(list);
       list.set(4, 44); // changeing the list element
       list.remove(2); //removes 2nd index
       list.add(888); // it adds the new element 888 at end of list
       System.out.println(list); // printing the updated list.
    }
}
