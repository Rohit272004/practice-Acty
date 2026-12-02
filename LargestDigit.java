import java.util.*;
public class LargestDigit {

    public static int largest(int n) {
        long num = Math.abs((long)n);
        int largest = 0 ;
        while (num > 0) {
            int digit = (int)num % 10;
            if(digit > largest) largest = digit ;
            num /= 10;
        }
        return largest;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        System.out.println(largest(num));
    }
}