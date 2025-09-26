import java.util.Scanner;
import java.util.Stack;

public class WordReverser {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String sentence = sc.nextLine();

        StringBuilder result = new StringBuilder();
        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < sentence.length(); i++) {
            char c = sentence.charAt(i);

            if (!Character.isWhitespace(c)) {
                stack.push(c);
            } else {
                // flush the stack (reversed word)
                while (!stack.isEmpty()) {
                    result.append(stack.pop());
                }
                result.append(c); // keep the space
            }
        }

        // flush last word
        while (!stack.isEmpty()) {
            result.append(stack.pop());
        }

        System.out.println("Reversed words: " + result.toString());
    }
}
