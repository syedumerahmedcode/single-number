public class Solution {
    public int singleNumber(int[] nums) {
        int result=0;
        for (int num : nums) {
            // XOR operation
            result ^= num;            
        }
        return result;
    }

}
