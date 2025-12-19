package OOPS.String;

import java.util.StringTokenizer;

public class TokenizerExample {
    public static void main(String[] args) {
        String text = "apple,banane,orange";
        StringTokenizer tokenizer = new StringTokenizer(text, ",");

        while (tokenizer.hasMoreTokens()) {
            System.out.println(tokenizer.nextToken());
        }
    }
}
