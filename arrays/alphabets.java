public class alphabets {
    public static void main(String[] args) {
        String alphabets = "";
        for(int i =0; i<26;i++){
          char ch = (char)('a' + i);
           System.out.println(ch);
            alphabets = alphabets+ch; //alphabets+=ch;
        }
        System.out.println(alphabets);
    }
}
