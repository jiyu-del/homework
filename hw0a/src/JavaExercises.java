
/**
 * Skeleton file for HW0A.
 * Exercises sourced from Practice-It by the University of Washington.
 * Original problems available at: https://practiceit.cs.washington.edu/
 *
 * @author Erik Kizior
 */
public class JavaExercises {

    /**
     * Prints a right-aligned triangle of stars ('*') with 5 lines.
     * The first row contains 1 star, the second 2 stars, and so on.
     * 
     * python 实现
     * def starTriangle(x):
            for spaces in range(x-1, -1, -1):
            print(" "*spaces + "*"*(x-spaces))
     */

    public static void starTriangle() {
        for (int i = 4; i >= 0; i--) {
            String res = " ".repeat(i);
            String sult = "*".repeat(5-i);
            System.out.println(res+sult);
        }
    }

    /**
     * Prints each character of a given string followed by its reverse index.
     * Example: printIndexed("hello") -> h4e3l2l1o0
     */
    /** 
    public static void printIndexed(String s) {
        String result = "";
        for (int i=s.length()-1; i >= 0; i--) {
            result += s.charAt(s.length()-i-1);
            result += Character.forDigit(i,10);
        }
        System.out.println(result);
    }
    */

    public static void printIndexed(String s) {
        StringBuilder sb = new StringBuilder();
        int n = s.length();
        for (int i = n-1; i >= 0; i--) {
            int rev = n - 1 - i;
            char c = s.charAt(rev);
            sb.append(c).append(i);
        }
        System.out.println(sb);
    }

    /**
     * Returns a new string where each character of the given string is repeated twice.
     * Example: stutter("hello") -> "hheelllloo"
     */
    public static String stutter(String s) {
        StringBuilder res = new StringBuilder();
        for (int i = 0; i < s.length(); i++) { 
            char m = s.charAt(i);
            res.append(m).append(m);
        }
        System.out.println(res);
        return res.toString();
    }

    /**
     * Determines the quadrant of a Cartesian coordinate (x, y).
     * Returns:
     *   1 for the first quadrant (x > 0, y > 0),
     *   2 for the second quadrant (x < 0, y > 0),
     *   3 for the third quadrant (x < 0, y < 0),
     *   4 for the fourth quadrant (x > 0, y < 0),
     *   0 if the point lies on an axis.
     */
    public static int quadrant(int x, int y) {
        if (x > 0 && y > 0) {
            return 1;
        } else if (x < 0 && y > 0) {
            return 2;
        } else if (x < 0 && y < 0) {
            return 3;
        } else if (x > 0 && y < 0) {
            return 4;
        }
        return 0;
    }

    public static void main(String[] args) {
        starTriangle();
        printIndexed("hello");
        System.out.println(stutter("hello"));
        System.out.println(quadrant(3, 4));  // Output: 1
        System.out.println(quadrant(-3, 4)); // Output: 2
        System.out.println(quadrant(-3, -4));// Output: 3
        System.out.println(quadrant(3, -4)); // Output: 4
        System.out.println(quadrant(0, 5));  // Output: 0
    }
}
