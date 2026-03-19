import java.util.Arrays;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");
        /**
         * Given a non-empty array of integers nums, every element appears twice except for one. Find that single one.
        
        You must implement a solution with a linear runtime complexity and use only constant extra space.
        
        
        
        Example 1:
        
        Input: nums = [2,2,1]
        
        Output: 1
        
        Example 2:
        
        Input: nums = [4,1,2,1,2]
        
        Output: 4
        
        Example 3:
        
        Input: nums = [1]
        
        Output: 1
         */
        int[] input = { 4, 1, 2, 1, 2 };
        Solution solution = new Solution();
        int result=solution.singleNumber(input);
        System.out.println("For the given input: "+Arrays.toString(input)+", the number which appears only once is: "+result);
    }
}
