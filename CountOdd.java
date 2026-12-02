import java.util.*;
public class CountOdd{
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        int num1 = sc.nextInt();
        long num = Math.abs((long)num1);

        int oddCount = 0 ;
        
        if(num == 0){
            oddCount = 0 ;
        }

        while(num > 0){
            if((num%10) % 2 == 1){
                oddCount++;
            }
            num /=10;
        }
        System.out.println("Odd count is "+ oddCount);
    }
}