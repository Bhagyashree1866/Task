package assignment1;

import java.util.*;

public class FirstMissingPositive {
    public static void main(String[] args) {
        int[] arr = {3, 4, -1, 1};

        HashSet<Integer> set = new HashSet<>();

        for (int j : arr) {
            if (j > 0)
                set.add(j);
        }

        int missing = 1;
        while (set.contains(missing)) {
            missing++;
        }

        System.out.println("First Missing Positive: " + missing);
    }
}

