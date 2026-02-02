import java.util.*;

public class DuplicateParenthesis {
    public static boolean isValid(String str) {
        Stack<Character> s = new Stack<>();
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (ch == ')') {
                int count = 0;
                while (!s.isEmpty() && s.peek() != '(') {
                    s.pop();
                    count++;
                }
                if (s.isEmpty()) return false; 
                if (count < 1) return true; // duplicate found
                s.pop(); // remove '('
            } else {
                s.push(ch);
            }
        }
        return false;
    }

    public static void main(String args[]) {
        String str1 = "((a+b))";
        String str2 = "(a+(b)/c)";
        String str3 = "(a+b*(c-d))";
        System.out.println(isValid(str1)); // true → duplicate
        System.out.println(isValid(str2)); // false
        System.out.println(isValid(str3)); // false
    }
}
