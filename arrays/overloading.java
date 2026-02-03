public class overloading {
    public static void main(String[] args) {
        //function overloading means calling the same function with different parameters.
        fun("iam bunty");//change numbers and strings here for better understanding.
        fun(67);
       int ans= fun(3,4);
       System.out.println(ans);
       int ans1 =fun(5,78,43);
       System.out.println(ans1);
        
    }
    static void fun(String name){//this is method for string
        System.out.println(name);
    }
    static void fun(int a){        //this is method for int
        System.out.println(a);
    }
    static int fun(int c, int d){
        return c+d;
    }
    static int fun(int c, int d,int e){
        return c+d+e;
    }
    
    }
    

