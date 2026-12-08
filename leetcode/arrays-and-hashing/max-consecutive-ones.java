/**
 * Problem: 0485. Max Consecutive Ones
 * Link: https://leetcode.com/problems/max-consecutive-ones/
 * Pattern: Streak Counter / Running State with Reset
 *
 * Approach:
 * - Track the current consecutive streak of `1`s (`count`) and the best streak
 *   seen so far (`ans`), both starting at `0`.
 * - Loop through `nums`: when `nums[i]` is `0`, reset `count` to `0` because the
 *   consecutive streak of `1`s is broken.
 * - Otherwise (`nums[i]` is `1`), increment `count` by `1`.
 * - After updating `count`, update `ans` if `count` is greater than `ans`.
 * - Return `ans` once the loop finishes.
 *
 * Complexity:
 * - Time: O(n) — Single pass through `nums` of length n.
 * - Space: O(1) — Uses only two integer counters (`ans` and `count`).
 */
class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int ans = 0;
        int count = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 0) {
                count = 0;
            } else {
                count++;
            }

            if (count > ans) {
                ans = count;
            }
        }

        return ans;
    }
}