/**
 * File: Lab11Prob01.java
 * Class: CSCI 1302
 * Author: Marleny Olan-Sanchez
 * Created on: Nov 21, 2025
 * Last Modified: Nov 21, 2025
 * Description: Implements recursiveAbstract() using the given recurrence relation.
 */
public class Lab12Prob01 {

    public static int recursiveAbstract(int n) {
        if (n == 0) return 1;
        if (n == 1) return 3;
        if (n == 2) return 4;
        return recursiveAbstract(n - 3) * (recursiveAbstract(n - 2) - recursiveAbstract(n - 1));
    }

    public static void main(String[] args) {
        for (int i = 0; i < 8; i++) {
            System.out.println("f(" + i + ") = " + recursiveAbstract(i));
        }
    }
}