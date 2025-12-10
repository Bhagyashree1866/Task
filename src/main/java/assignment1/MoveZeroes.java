package assignment1;

public class MoveZeroes {
    public static void main(String[] args) {
        int[] arr = {0,1,0,3,12};

        int index = 0;
        int[] result = new int[arr.length];

        for (int x : arr) {
            if (x != 0) {
                result[index++] = x;
            }
        }

        System.out.print("After Moving Zeroes: ");
        for (int x : result)
            System.out.print(x + " ");
    }
}

