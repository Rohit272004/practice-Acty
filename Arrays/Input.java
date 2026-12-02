import java.util.*;
public class Input{
    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);

        //input length is known
        // int len = sc.nextInt();
        // int [] nums = new int[len];

        // for(int i = 0 ; i < nums.length ; i++){
        //     nums[i] = sc.nextInt();
        // }
        // for(int n : nums){
        //     System.out.print(n + " ");
        // }
        // sc.close();

        //space or comma seperated values

        String nums = sc.nextLine();

        if(nums.startsWith("[") && nums.endsWith("]")){
            nums = nums.substring(1 ,nums.length()-1);
        }
        String []ch = nums.split(",");

        ArrayList <Integer> list = new ArrayList<>();
        for(String num : ch){
            // int digit = Integer.parseInt(num);
            list.add(Integer.parseInt(num));
        }

        for(int n : list){
            System.out.print(n + " ");
        }
    }
}