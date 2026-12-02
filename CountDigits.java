import java.util.*;
public class CountDigits{

    public static int countDigits(long num){
        int count = 0 ;
        while(num > 0){
            num /= 10 ;
            count++;
        }
        return count ;
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int num1 = sc.nextInt();

        // Uses the absolute value because the minus sign is not a digit. 
        long num = Math.abs((long) num1);

        int count = 0;

        // The number 0 still has one digit, so handle it separately. 
        if (num1 == 0) {
            count = 1 ;
        }
        count = countDigits(num);
        System.out.println("Number of digits is "+ count);
    }   
}