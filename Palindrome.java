import java.util.*;
public class Palindrome {

    public static boolean isPalindrome(int n) {
        // Negative numbers cannot be palindromes.
        if (n < 0) return false;

        int original = n;

        long rev = 0;

        while (n > 0) {
            int digit = n % 10;
            rev = rev * 10 + digit;
            n /= 10;
        }
        return rev == original;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        System.out.println(isPalindrome(num));
    }
}