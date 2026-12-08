
class Solution {
    public int minimumAverageDifference(int[] nums) {
        long total = 0, sum = 0;
        long min = Long.MAX_VALUE;
        int ans = 0, n = nums.length;

        for (int x : nums)
            total += x;

        for (int i = 0; i < n; i++) {
            sum += nums[i];

            long left = sum / (i + 1);
            long right = (i == n - 1) ? 0 : (total - sum) / (n - i - 1);

            long diff = Math.abs(left - right);

            if (diff < min) {
                min = diff;
                ans = i;
            }
        }

        return ans;
    }
}
