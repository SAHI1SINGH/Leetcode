// 0 ms | 42.3 MB
class Solution {
    int sum = 0;

    public int subsetXORSum(int[] nums) {
        findSubsets(nums, 0, 0);
        return sum;
    }

    void findSubsets(int[] nums, int index, int xor) {

        // Base condition: All elements processed
        if (index == nums.length) {
            sum += xor;
            return;
        }

        // Choice 1: Include current element
        findSubsets(nums, index + 1, xor ^ nums[index]);

        // Choice 2: Exclude current element
        findSubsets(nums, index + 1, xor);
    }
}
