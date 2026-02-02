import java.util.*;

public class Nextgureater {
    public static void greaterElement(int arr[], int greater[]) {
        Stack<Integer> s = new Stack<>();

        // Traverse from right to left
        for (int i = arr.length - 1; i >= 0; i--) {
            // Pop smaller or equal elements
            while (!s.isEmpty() && s.peek() <= arr[i]) {
                s.pop();
            }

            // If stack empty -> no greater element
            if (s.isEmpty()) {
                greater[i] = -1;
            } else {
                greater[i] = s.peek();
            }

            // Push current element into stack
            s.push(arr[i]);
        }
    }

    public static void main(String args[]) {
        int arr[] = {6, 8, 0, 1, 3};
        int greater[] = new int[arr.length];
        greaterElement(arr, greater);

        for (int i = 0; i < arr.length; i++) {
            System.out.print(greater[i] + " ");
        }
    }
}
