import java.util.*;

public class PushBottom {
    public static void pushAtBottom(Stack<Integer> s, int data) {
        if (s.isEmpty()) {
            s.push(data);
            return;
        }
        int top = s.pop();
        pushAtBottom(s, data);
        s.push(top);
    }

    public static void main(String args[]) {
        Stack<Integer> s = new Stack<>();
        s.push(1);
        s.push(2);
        s.push(3); // Stack (bottom to top): [1, 2, 3]

        pushAtBottom(s, 4); // Stack (bottom to top): [4, 1, 2, 3]

        // --- FIX IS HERE ---
        // Loop while the stack is NOT empty
        while (!s.isEmpty()) { 
            System.out.println(s.pop());
        }
    }
}