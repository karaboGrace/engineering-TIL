/**
 * Problem: 0053. Maximum Subarray
 * Link: https://leetcode.com/problems/maximum-subarray/
 * Pattern: Dynamic Programming / Kadane's Algorithm (Running Sum with Reset)
 *
 * Approach:
 * - Initialize `currentSum` and `maxSoFar` to `nums[0]`.
 * - For each remaining element starting at index 1, if `currentSum` is negative,
 *   reset `currentSum` to `0` because carrying a negative prefix only lowers
 *   a future subarray sum.
 * - Add `nums[i]` to `currentSum` and update `maxSoFar` whenever `currentSum`
 *   exceeds `maxSoFar`.
 *
 * Complexity:
 * - Time: O(n) — Single pass through `nums` of length n.
 * - Space: O(1) — Uses only a few scalar integer variables.
 */
public class Solution {
    public static void main(String[] args) {
        int[] nums = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        Solution sol = new Solution();
        System.out.println(sol.maxSubArray(nums)); // 6
    }

    public int maxSubArray(int[] nums) {
        int currentSum = nums[0];
        int maxSoFar = nums[0];

        for (int i = 1; i < nums.length; i++) {
            if (currentSum < 0) {
                currentSum = 0;
            }
            currentSum += nums[i];

            if (maxSoFar < currentSum) {
                maxSoFar = currentSum;
            }
        }

        return maxSoFar;
    }
}