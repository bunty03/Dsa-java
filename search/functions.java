public class functions {
    public static void main(String[] args) {
       String message= greet(); //system call
       System.out.println(message);
    } 
    static String greet() {
        String greeting="Happy birthday akka";
        return greeting; //return type
    }
}
