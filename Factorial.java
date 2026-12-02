import java.util.*;
public class Factorial {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        long fact = 1;
        for(int i = num ; i > 0 ; i--){
            fact = fact * i ;
        }

        System.out.println(fact);
    }
}