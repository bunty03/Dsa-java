public class print5noss {
    //printing user input numbers 
    public static void main(String[] args) {
        number(1);
    }
    static void number(int n){
        if(n == 8){
            System.out.println(8);
            return;
        }
        System.out.print(n); //printing in a one line i.e not printing the nos in next line.
        number(n+1);
    }
}
