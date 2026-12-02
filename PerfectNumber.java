import java.util.*;
public class PerfectNummber{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        long sum = 0 ;
        for(int i = 1 ; i < Math.sqrt(num); i++){
            if(num % i == 0){
                sum+= i;
                if(num /i != num){
                    sum += num/i ;
                }
            }
        }
        System.out.println((num == sum) ? true : false);
    }
}