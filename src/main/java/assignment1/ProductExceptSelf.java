package assignment1;

import java.util.*;

public class ProductExceptSelf {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4};

        HashSet<Integer> set = new HashSet<>();
        int product = 1;

        for (int x : arr) {
            set.add(x);
            product *= x;
        }

        System.out.print("Output: ");
        for (int x : arr) {
            System.out.print(product / x + " ");
        }
    }
}

