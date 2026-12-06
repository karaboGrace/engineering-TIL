/**
 * Problem: 0152. Maximum Product Subarray
 * Link: https://leetcode.com/problems/maximum-product-subarray/
 * Pattern: Dynamic Programming / Running Min-Max State
 *
 * Approach:
 * - Unlike addition in Maximum Subarray, multiplying by a negative number flips
 *   the sign of a product: a very negative product times a negative number can
 *   become a large positive product.
 * - Track both `maxProduct` (largest product ending at index i) and `minProduct`
 *   (smallest/most-negative product ending at index i), initialized to `nums[0]`.
 * - For each index from 1 onward:
 *   - If `nums[i]` is positive, update `maxProduct` and `minProduct` by comparing
 *     `nums[i]` against multiplying the previous `maxProduct` or `minProduct` by `nums[i]`.
 *   - If `nums[i]` is negative or zero, save `maxProduct * nums[i]` in `temp`, compute
 *     the new `maxProduct` using `minProduct * nums[i]`, and compute the new `minProduct`
 *     using `temp` (the old `maxProduct * nums[i]`).
 * - Update `result` with the maximum value of `maxProduct` seen so far, then return `result`.
 *
 * Complexity:
 * - Time: O(n) — Single pass through `nums` of length n.
 * - Space: O(1) — Uses only a few scalar integer variables.
 */
class Solution {
    public int maxProduct(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }

        int maxProduct = nums[0];
        int minProduct = nums[0];
        int result = nums[0];

        for (int i = 1; i < nums.length; i++) {
            if (nums[i] > 0) {
                maxProduct = Math.max(nums[i], maxProduct * nums[i]);
                minProduct = Math.min(nums[i], minProduct * nums[i]);
            } else {
                int temp = maxProduct * nums[i];
                maxProduct = Math.max(nums[i], minProduct * nums[i]);
                minProduct = Math.min(nums[i], temp);
            }
            result = Math.max(maxProduct, result);
        }

        return result;
    }
}