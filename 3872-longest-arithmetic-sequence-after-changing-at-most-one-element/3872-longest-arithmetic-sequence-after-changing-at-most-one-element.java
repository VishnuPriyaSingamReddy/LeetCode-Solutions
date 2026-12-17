
class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        int[] diff = new int[n - 1];
        for (int i = 0; i < n - 1; i++) {
            diff[i] = nums[i + 1] - nums[i];
        }

        int[] left = new int[n - 1];
        int[] right = new int[n - 1];

        left[0] = 1;
        for (int i = 1; i < n - 1; i++) {
            left[i] = (diff[i] == diff[i - 1])
                    ? left[i - 1] + 1 : 1;
        }

        right[n - 2] = 1;
        for (int i = n - 3; i >= 0; i--) {
            right[i] = (diff[i] == diff[i + 1])
                    ? right[i + 1] + 1 : 1;
        }

        // Change first or last element
        int ans = Math.max(
            longest(nums, 1, n - 1) + 1,
            longest(nums, 0, n - 2) + 1
        );

        // Try changing every middle element
        for (int i = 1; i < n - 1; i++) {

            int sum = nums[i - 1] + nums[i + 1];

            // Replacement must be an integer
            if (sum % 2 != 0) continue;

            int d = sum / 2 - nums[i - 1];

            int l = 0, r = 0;

            if (i >= 2 && diff[i - 2] == d) {
                l = left[i - 2];
            }

            if (i + 1 < n - 1 && diff[i + 1] == d) {
                r = right[i + 1];
            }

            ans = Math.max(ans, l + r + 3);
        }

        return Math.min(ans, n);
    }

    // Longest arithmetic subarray in a given range
    private int longest(int[] nums, int start, int end) {
        int best = 1;
        int curr = 1;

        if (end - start + 1 <= 1) return 1;

        curr = 2;
        best = 2;

        for (int i = start + 2; i <= end; i++) {
            if (nums[i] - nums[i - 1] ==
                nums[i - 1] - nums[i - 2]) {
                curr++;
            } else {
                curr = 2;
            }

            best = Math.max(best, curr);
        }

        return best;
    }
}
