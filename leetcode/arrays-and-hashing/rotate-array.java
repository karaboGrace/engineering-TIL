/**
 * Problem: 0189. Rotate Array
 * Link: https://leetcode.com/problems/rotate-array/
 * Pattern: Array Reversal / Two Pointers (In-Place Three-Step Reverse)
 *
 * Approach:
 * - Reduce `k` modulo `n` (`k = k % n`) because rotating by `n` steps brings
 *   the array back to its original position.
 * - Reverse the entire array from `0` to `n - 1` so the trailing `k` elements
 *   move to the front (in reversed order).
 * - Reverse the first `k` elements (`0` to `k - 1`) to restore their relative order.
 * - Reverse the remaining `n - k` elements (`k` to `n - 1`) to restore their relative order.
 *
 * Complexity:
 * - Time: O(n) — Each element is swapped at most a constant number of times across three reversals.
 * - Space: O(1) — Swaps elements in place using only index and temporary variables.
 */
class Solution {
    public void rotate(int[] nums, int k) {
        if (nums == null || nums.length == 0) {
            return;
        }

        int n = nums.length;
        k = k % n;

        reverse(nums, 0, n - 1);
        reverse(nums, 0, k - 1);
        reverse(nums, k, n - 1);
    }

    public void reverse(int[] nums, int start, int end) {
        int i = start;
        int j = end;
        while (i < j) {
            int temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;
            i++;
            j--;
        }
    }
}