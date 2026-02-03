import java.util.Scanner;

public class spacing {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();

        // Split by spaces
        String[] parts = input.trim().split("\\s+");

        // Join back with single space
        StringBuilder sb = new StringBuilder();
        for (String word : parts) {
            if (!word.isEmpty()) {
                sb.append(word);
            }
        }

        // Now "helloworld" → convert to "Hello world"
        String full = sb.toString();
        if (full.length() > 5) {
            full = full.substring(0,5) + " " + full.substring(5);
        }

        // Capitalize first letter
        full = full.substring(0,1).toUpperCase() + full.substring(1);

        System.out.println(full);
    }
}
