package algo;

import java.util.Arrays;

public class StringReverseVowels {
    public static void main(String[] args) {
        System.out.println("Answer = " + reverseVowels("leetcode"));
    }
    public static String reverseVowels(String s) {
        if (s == null || s.length() == 0) {
            return "";
        }
        char[] chars = s.toCharArray();

        int i = 0;
        int j = s.length() -1;
        while (i < j) {
            boolean iIsVowel = isVowel(chars[i]);
            boolean jIsVowel = isVowel(chars[j]);
            if (iIsVowel && jIsVowel) {
                swap(chars, i, j);
                i++;        // increment here as well
                j--;
            }
            if (!iIsVowel)
                i++;
            if (!jIsVowel)
                j--;

        }
        return new String(chars);
    }

    public static void swap(char[] a, int i, int j) {
        char temp = a[i];
        a[i] = a[j];
        a[j] = temp;
    }
    public static boolean isVowel(char c) {
        return (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u'
                || c == 'A' || c == 'E' || c == 'I' || c == 'O' || c == 'U');

    }
}
