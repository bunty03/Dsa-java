public class fibonacci_formulae {

    public static void main(String[] args) {
    System.out.println(fiboformulae(5));
    }

static int fiboformulae(int n){
    return (int) (Math.pow(((1+ Math.sqrt(5)) / 2), n) / Math.sqrt(5));
}
}
