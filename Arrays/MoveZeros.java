public class MoveZeros{
    public static void main(String args[]){
        int i = 0 ;
        for(int j = 0 ; j < nums.length ; j++){
            if(nums[j] != 0) {
                int temp = nums[j];
                nums[j] = nums[i];
                nums[i] = temp;
                i++;
            }
        }
    }
}