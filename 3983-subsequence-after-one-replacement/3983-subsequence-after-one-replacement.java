class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        if (n > m) return false;

        int[] left = new int[n + 1];
        int[] right = new int[n + 1];

        Arrays.fill(left, m);
        Arrays.fill(right, -1);

        left[0] = -1;

        for (int i = 0; i < n; i++) {
            for (int j = left[i] + 1; j < m; j++) {
                if (s.charAt(i) == t.charAt(j)) {
                    left[i + 1] = j;
                    break;
                }
            }
        }

        right[n] = m;

        for (int i = n - 1; i >= 0; i--) {
            for (int j = right[i + 1] - 1; j >= 0; j--) {
                if (s.charAt(i) == t.charAt(j)) {
                    right[i] = j;
                    break;
                }
            }
        }

        if (left[n] < m) return true;

        for (int i = 0; i < n; i++) {
            if (left[i] + 1 < right[i + 1]) {
                return true;
            }
        }

        return false;
    }
}