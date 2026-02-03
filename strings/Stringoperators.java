import java.util.ArrayList;

public class Stringoperators {
    public static void main(String[] args) {
        System.out.println('a'+'b');
        System.out.println("a" + "b");
        System.out.println("56" + "78");
        System.out.printf("My name is %s and iam %s","Bunty","damnn cool");
        System.out.println();
        System.out.printf("pi is %f.3",Math.PI);
        System.out.println();
        System.out.printf("a"+ 4);
        System.out.println();
        System.out.println(4+"t");
        System.out.println("bunty"+ new ArrayList<>()); //ArrayList<>() is object but converted into toString.
        
}
    }
    
