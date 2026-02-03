public class Buddystrings {
    class Solution {
    public boolean buddyStrings(String s, String goal) {
        StringBuilder sb = new StringBuilder(goal);
        String reversed = sb.reverse().toString();
        if(s.equals(reversed)){
            return true;
        }
        return false;
    }
}
public static void main(String[] args) {
    String s = "ab";
    String goal = "ba";
    System.out.println(Buddystrings("ab","ba"));
}
}
