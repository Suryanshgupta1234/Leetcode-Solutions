import java.util.ArrayList;

public class Pairsum {

    public static boolean Pairs(ArrayList<Integer> list, int target) {
        int n = list.size();
        if (n < 2) {
            return false; // Can't make a pair with less than 2 elements.
        }

        // 1. Find the pivot point (the index of the largest element).
        // The element right after the pivot is the smallest.
        int pivot = -1;
        for (int i = 0; i < n - 1; i++) {
            if (list.get(i) > list.get(i + 1)) {
                pivot = i;
                break;
            }
        }

        int lp = (pivot + 1) % n; // Left pointer is at the smallest element
        int rp = pivot;           // Right pointer is at the largest element

        // If the array was not rotated (i.e., it's already sorted)
        if (pivot == -1) {
            lp = 0;
            rp = n - 1;
        }

        // 2. Move pointers towards each other, wrapping around the array.
        while (lp != rp) {
            int currentSum = list.get(lp) + list.get(rp);

            // Case 1: Pair found
            if (currentSum == target) {
                System.out.println("Pair found: " + list.get(lp) + " + " + list.get(rp));
                return true;
            }

            // Case 2: Sum is less than target, need a larger number.
            // Move left pointer forward.
            if (currentSum < target) {
                lp = (lp + 1) % n;
            } else { // Case 3: Sum is greater than target, need a smaller number.
                // Move right pointer backward.
                rp = (n + rp - 1) % n;
            }
        }

        // No pair was found
        return false;
    }

    public static void main(String args[]) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(11);
        list.add(15);
        list.add(6);
        list.add(8);
        list.add(9);
        list.add(10);

        int target1 = 16; // This pair exists (6 + 10)
        System.out.println("Target " + target1 + ": " + Pairs(list, target1));

        System.out.println("-----------");

        int target2 = 5; // This pair does not exist
        System.out.println("Target " + target2 + ": " + Pairs(list, target2));
    }
}