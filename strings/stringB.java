
import java.util.Arrays;

public class stringB {
    public static void main(String[] args) {
        StringBuilder builder = new StringBuilder();
        for(int i =0;i<26;i++){
            char ch = (char)('a'+i);
            builder.append(ch);
        }
        System.out.println(builder);
        builder.reverse(); // we can use many functions i.e bulder.   and select the function and printit..
        System.out.println(builder);
 
        //Try different types of functions of name.
        builder.append("   hello");
        System.out.println(builder);

        String name = "Uppunuthula ompratham";
        System.out.println(Arrays.toString(name.toCharArray()));
        System.out.println("           Bunty".strip()); //strip is used to remove white space......
        System.out.println(name.toUpperCase());
        System.out.println(name.compareTo("prat")); 
        System.out.println(name.repeat(2));
        System.out.println(Arrays.toString(name.split(" "))); //cut the spaces and keeps in the array.
    }
}
