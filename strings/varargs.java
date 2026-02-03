

import java.util.Arrays;

public class varargs{
    public static void main(String[] args) {
        fun(2, 3,5,7,8,99,76,55);
        funny(10, 29, "hello bunty","iam a student","IIIT college");
    }
    static void fun(int ...v){
        System.out.println(Arrays.toString(v));

    }
    static void funny(int a,int b,String ...v){
        System.out.println(Arrays.toString(v));
    }
}