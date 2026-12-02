import java.util.*;
public class MissingNumber{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = (n* (n+1))/2;
        int [] nums = {1,2,4,5};
        int sum2 = 0 ;
        for(int i = 0 ; i < nums.length ; i++){
            sum2 +=nums[i];
        }
        int missing = sum - sum2;
        System.out.println(missing);
    }
}