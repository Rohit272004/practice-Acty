import java.util.*;

public class GCD {
     public int gcdEuclidean(int a, int b) {
        // Convert both numbers to non-negative values first. 
        a = Math.abs(a);
        b = Math.abs(b);

        // Return 0 here so the undefined 0,0 case stays safe in code. 
        if (a == 0 && b == 0) {
            return 0;
        }

        while (b != 0) {
            // Store the current divisor before updating the pair. 
            int temp = b;

            // The remainder becomes the next smaller subproblem. 
            b = a % b;

            // Move the old divisor into a for the next iteration. 
            a = temp;
        }

        return a;
    }
    public static void main(String[] args) {
        int a = 48;
        int b = 18;
        System.out.println(gcdEuclidean(a, b));
    }
}