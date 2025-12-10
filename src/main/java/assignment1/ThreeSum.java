package assignment1;

import java.util.*;

public class ThreeSum {
    public static void main(String[] args) {
        int[] arr = {-1,0,1,2,-1,-4};

        HashSet<String> result = new HashSet<>();

        for (int i = 0; i < arr.length; i++) {
            HashSet<Integer> set = new HashSet<>();

            for (int j = i + 1; j < arr.length; j++) {
                int third = -arr[i] - arr[j];

                if (set.contains(third)) {
                    result.add(arr[i] + " " + arr[j] + " " + third);
                }

                set.add(arr[j]);
            }
        }

        System.out.println("Triplets:");
        for (String s : result)
            System.out.println(s);
    }
}

