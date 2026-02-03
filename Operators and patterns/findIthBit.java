public class findIthBit {
        //This is about finding i th bit of a number.
    public static void main(String[] args) {
        System.out.println(ans(3));
    }
    static int ans(int n){
        return (n&(1<<(n-1)));
    }
}
