package assignment1;

import java.util.HashSet;

public class LongestConsecutive {
    public static void main(String[] args) {

        int[] arr = {100, 4, 200, 1, 3, 2};

        // Step 1: Store all numbers in HashSet
        HashSet<Integer> set = new HashSet<>();

        for (int i = 0; i < arr.length; i++) {
            set.add(arr[i]);
        }

        int longest = 0;

        // Step 2: Check each number
        for (int i = 0; i < arr.length; i++) {

            int number = arr[i];

            // Step 3: Check if it is the start of a sequence
            if (!set.contains(number - 1)) {

                int current = number;
                int count = 1;

                // Step 4: Count consecutive numbers
                while (set.contains(current + 1)) {
                    current = current + 1;
                    count = count + 1;
                }

                // Step 5: Store maximum
                if (count > longest) {
                    longest = count;
                }
            }
        }

        System.out.println("Longest Consecutive Length : " + longest);
    }
}
