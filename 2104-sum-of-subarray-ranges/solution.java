// 15 ms | 46.1 MB
import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public long subArrayRanges(int[] nums) {
        return sumOfExtremes(nums, true)
             - sumOfExtremes(nums, false);
    }

    private long sumOfExtremes(int[] nums, boolean findMax) {
        Deque<Integer> stack = new ArrayDeque<>();
        int n = nums.length;
        long sum = 0;

        for (int right = 0; right <= n; right++) {
            // Pop when the current value ends the previous
            // element's range, or when we reach the array's end.
            while (!stack.isEmpty() &&
                   (right == n ||
                    (findMax
                        ? nums[stack.peek()] <= nums[right]
                        : nums[stack.peek()] >= nums[right]))) {

                int i = stack.pop();

                // The new stack top is the left boundary.
                int left = stack.isEmpty() ? -1 : stack.peek();

                long leftChoices = i - left;
                long rightChoices = right - i;

                sum += nums[i] * leftChoices * rightChoices;
            }

            // Store indices, not values.
            if (right < n) {
                stack.push(right);
            }
        }

        return sum;
    }
}