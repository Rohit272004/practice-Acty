import java.util.*;
public class PrimeNumber{
    public static boolean isPrime(int a){ //optimised function (iterated only till Sqrt of number)
        if( a == 2){
            return true;
        }
        for(int i = 2 ; i < Math.sqrt(a); i++){
            if(a % i == 0){
                return false ;
            }
        }
        return true ;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        boolean isPrime = isPrime(num);
        System.out.println(isPrime);
    }
}