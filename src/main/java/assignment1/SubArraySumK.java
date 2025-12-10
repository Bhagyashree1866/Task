package assignment1;

import java.util.*;

public class SubArraySumK {
    public static void main(String[] args) {
        int[] arr = {1,1,1};
        int k = 2;

        HashSet<Integer> set = new HashSet<>();
        set.add(0);

        int sum = 0;
        int count = 0;

        for (int x : arr) {
            sum += x;

            if (set.contains(sum - k)) {
                count++;
            }

            set.add(sum);
        }

        System.out.println("Subarrays Count: " + count);
    }
}
