import java.util.*;
public class ReverseDigits{
    // public static void main(String args[]){
    //     Scanner sc = new Scanner(System.in);
    //     int num1 = sc.nextInt();

    //     long num = Math.abs((long)num1);

    //     int reversedNumber = 0 ;
    //     while(num > 0){
    //         int digit = (int)num % 10 ;
    //         reversedNumber = reversedNumber * 10 + digit;

    //         num /= 10 ;

    //     }
    //     System.out.println(reversedNumber);
    // }

    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        boolean isNegative = num < 0;
 
        String s = String.valueOf(Math.abs(num));
 
        // Reverse the string using StringBuilder.
        String reversed = new StringBuilder(s).reverse().toString();
 
        int reversedNum = Integer.parseInt(reversed);
        System.out.println(isNegative ? -reversedNum : reversedNum);
    }
}