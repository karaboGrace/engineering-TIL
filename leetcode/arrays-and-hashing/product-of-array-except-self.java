/**
 * Problem: 0238. Product of Array Except Self
 * Link: https://leetcode.com/problems/product-of-array-except-self/
 * Pattern: Prefix & Suffix Products (Running Left/Right Multiplication)
 *
 * Approach:
 * - For any index i, the product of all elements except `nums[i]` equals
 *   (product of all elements to the left of i) * (product of all elements to the right of i).
 * - Build `left` where `left[i]` holds the product of elements strictly before index i
 *   (starting with `left[0] = 1`).
 * - Build `right` where `right[i]` holds the product of elements strictly after index i
 *   (starting with `right[n - 1] = 1`).
 * - Multiply `left[i] * right[i]` into `output[i]` for each index i and return `output`.
 *
 * Complexity:
 * - Time: O(n) — Three separate linear passes over `nums` of length n.
 * - Space: O(n) — Allocates `left` and `right` arrays of size n (excluding the `output` array).
 */
class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] left = new int[n];
        int[] right = new int[n];
        int[] output = new int[n];

        left[0] = 1;
        right[n - 1] = 1;

        for (int i = 1; i < n; i++) {
            left[i] = left[i - 1] * nums[i - 1];
        }

        for (int i = n - 2; i >= 0; i--) {
            right[i] = right[i + 1] * nums[i + 1];
        }

        for (int i = 0; i < n; i++) {
            output[i] = left[i] * right[i];
        }

        return output;
    }
}