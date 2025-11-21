/**
 * File: Lab11Prob03.java
 * Class: CSCI 1302
 * Author: Marleny Olan-Sanchez
 * Created on: Nov 21, 2025
 * Last Modified: Nov 21, 2025
 * Description: Implements reverseString() using a helper method.
 */
public class Lab12Prob03 {

    public static String reverseString(String s) {
        return reverseString(s, s.length() - 1);
    }

    private static String reverseString(String s, int index) {
        if (index == 0) return s.charAt(0) + "";
        return s.charAt(index) + reverseString(s, index - 1);
    }

    public static void main(String[] args) {
        System.out.println(reverseString("hello"));   // olleh
        System.out.println(reverseString("CSCI"));    // ICSC
    }
}