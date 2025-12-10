package assignment1;

import java.util.HashSet;

public class LongestSubstring {
    public static void main(String[] args) {

        String s = "pwwkew";
        int maxLength = 0;

        // Move start of substring
        for (int i = 0; i < s.length(); i++) {

            HashSet<Character> set = new HashSet<>();
            int count = 0;

            // Move end of substring
            for (int j = i; j < s.length(); j++) {

                char ch = s.charAt(j);

                // If character already present, stop
                if (set.contains(ch)) {
                    break;
                }

                set.add(ch);   // add new character
                count++;       // increase length
            }

            // store maximum length
            if (count > maxLength) {
                maxLength = count;
            }
        }

        System.out.println("Longest Substring Length : " + maxLength);
    }
}
