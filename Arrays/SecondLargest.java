import java.util.*;
public class Largest {
    public static void main(String args[]){
        int[] nums = {1,4,2,56,24};
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;
        for(int i = 0 ; i < nums.length ; i++){
            if(nums[i] > largest) {
                secondLargest = largest;
                largest = nums[i];
            }
            if(nums[i] < largest && nums[i] > secondLargest){
                secondLargest = nums[i];
            }
        }
        System.out.println(secondLargest);
    }
}