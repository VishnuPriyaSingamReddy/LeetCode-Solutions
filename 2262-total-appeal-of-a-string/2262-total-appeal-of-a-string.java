
class Solution {
    public long appealSum(String s) {
        long ans = 0;
        int[] last = new int[26];

        java.util.Arrays.fill(last, -1);

        long sum = 0;

        for (int i = 0; i < s.length(); i++) {
            int idx = s.charAt(i) - 'a';

            sum += i - last[idx];
            ans += sum;

            last[idx] = i;
        }

        return ans;
    }
}
