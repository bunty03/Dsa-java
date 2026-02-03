import java.math.BigInteger;

class stringproduct {
    public String addStrings(String num1, String num2) {
        return new BigInteger(num1).add(new BigInteger(num2)).toString();
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(sol.addStrings("123", "456"));  
        // 579

        System.out.println(sol.addStrings("999999999999999999999999", "1"));  
        // 1000000000000000000000000
    }
}
