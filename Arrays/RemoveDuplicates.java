
import java.util.*;

public class Main {
    public static void main(String[] args) {

        int[] nums = {1, 1, 2, 2, 3, 4, 4};

        if (nums.length == 0) {
            return;
        }

        int i = 1;

        for (int j = 1; j < nums.length; j++) {

            if (nums[j] != nums[i - 1]) {
                nums[i] = nums[j];
                i++;
            }
        }

        for (int k = 0; k < i; k++) {
            System.out.print(nums[k] + " ");
        }

        System.out.println("\nUnique elements: " + i);
    }
}
