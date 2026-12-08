import java.util.Random;

/**
 * Problem: 0973. K Closest Points to Origin
 * Link: https://leetcode.com/problems/k-closest-points-to-origin/
 * Pattern: Quickselect / Partitioning (Partial Selection Without Full Sort)
 *
 * Approach:
 * - Compare squared Euclidean distance (`x^2 + y^2`) from the origin `(0, 0)`
 *   instead of taking square roots, since `sqrt` is strictly increasing and
 *   preserves distance order.
 * - Use Quickselect with a randomly chosen pivot to partition `points` in place
 *   so elements smaller than the pivot move left of index `i` and larger ones
 *   move right.
 * - Stop once `pivotIndex` lands at `k - 1` (meaning indices `0` through `k - 1`
 *   contain the `k` closest points, though not necessarily sorted among themselves).
 * - Adjust `left` or `right` to search only the side containing index `k - 1`.
 * - Copy the first `k` points into `result` and return it.
 *
 * Complexity:
 * - Time: O(n) average case (expected linear time with random pivot selection);
 *   O(n^2) worst case if partitions are repeatedly unbalanced.
 * - Space: O(1) auxiliary space (in-place swaps and index variables, excluding
 *   the returned `result` array; recursion is iterative here, using no call stack).
 */
class Solution {
    private final Random random = new Random();

    public int[][] kClosest(int[][] points, int k) {
        int left = 0;
        int right = points.length - 1;

        while (left <= right) {
            int pivotIndex = partition(points, left, right);
            if (pivotIndex == k - 1) {
                break;
            } else if (pivotIndex < k - 1) {
                left = pivotIndex + 1;
            } else {
                right = pivotIndex - 1;
            }
        }

        int[][] result = new int[k][2];
        for (int i = 0; i < k; i++) {
            result[i] = points[i];
        }
        return result;
    }

    private int partition(int[][] points, int left, int right) {
        int pivotIndex = left + random.nextInt(right - left + 1);
        int[] pivotPoint = points[pivotIndex];
        swap(points, pivotIndex, right);

        int i = left;
        for (int j = left; j < right; j++) {
            if (compare(points[j], pivotPoint) < 0) {
                swap(points, i, j);
                i++;
            }
        }
        swap(points, i, right);
        return i;
    }

    private int compare(int[] point1, int[] point2) {
        long dist1 = (long) point1[0] * point1[0] + (long) point1[1] * point1[1];
        long dist2 = (long) point2[0] * point2[0] + (long) point2[1] * point2[1];
        return Long.compare(dist1, dist2);
    }

    private void swap(int[][] points, int i, int j) {
        int[] temp = points[i];
        points[i] = points[j];
        points[j] = temp;
    }
}