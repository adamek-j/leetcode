package TwoSumO2;

import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);

        int n = s.nextInt();
        int[] nums = new int[n];

        for(int i = 0; i < nums.length; i++){
            nums[i] = s.nextInt();
        }

        int target = s.nextInt();

        Solution sol = new Solution();
        int[] ans = sol.twoSum(nums, target);

        System.out.println(Arrays.toString(ans));
        s.close();

    }
}
