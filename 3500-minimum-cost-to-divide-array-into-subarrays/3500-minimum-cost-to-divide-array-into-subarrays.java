
class Solution {

    class Line {
        long m, b;

        Line(long m, long b) {
            this.m = m;
            this.b = b;
        }

        long get(long x) {
            return m * x + b;
        }
    }

    class LiChao {
        long[] xs;
        Line[] tree;
        int n;

        LiChao(long[] xs) {
            this.xs = xs;
            this.n = xs.length;
            tree = new Line[4 * n];
        }

        void add(Line line) {
            add(line, 1, 0, n - 1);
        }

        void add(Line line, int node, int l, int r) {
            if (tree[node] == null) {
                tree[node] = line;
                return;
            }

            int mid = (l + r) / 2;

            boolean left = line.get(xs[l]) < tree[node].get(xs[l]);
            boolean middle = line.get(xs[mid]) < tree[node].get(xs[mid]);

            if (middle) {
                Line temp = tree[node];
                tree[node] = line;
                line = temp;
            }

            if (l == r) return;

            if (left != middle) {
                add(line, node * 2, l, mid);
            } else {
                add(line, node * 2 + 1, mid + 1, r);
            }
        }

        long query(int idx) {
            return query(idx, 1, 0, n - 1);
        }

        long query(int idx, int node, int l, int r) {
            long ans = Long.MAX_VALUE / 4;

            if (tree[node] != null) {
                ans = tree[node].get(xs[idx]);
            }

            if (l == r) return ans;

            int mid = (l + r) / 2;

            if (idx <= mid) {
                return Math.min(ans,
                    query(idx, node * 2, l, mid));
            } else {
                return Math.min(ans,
                    query(idx, node * 2 + 1, mid + 1, r));
            }
        }
    }

    public long minimumCost(int[] nums, int[] cost, int k) {

        int n = nums.length;

        long[] p = new long[n + 1];
        long[] c = new long[n + 1];

        for (int i = 0; i < n; i++) {
            p[i + 1] = p[i] + nums[i];
            c[i + 1] = c[i] + cost[i];
        }

        long INF = Long.MAX_VALUE / 4;

        long[] prev = new long[n + 1];
        java.util.Arrays.fill(prev, INF);
        prev[0] = 0;

        long answer = INF;

        for (int t = 1; t <= n; t++) {

            int len = n - t + 1;
            long[] xs = new long[len];

            for (int i = t; i <= n; i++) {
                xs[i - t] = p[i] + (long) k * t;
            }

            LiChao lichao = new LiChao(xs);

            long[] curr = new long[n + 1];
            java.util.Arrays.fill(curr, INF);

            for (int i = t; i <= n; i++) {

                int j = i - 1;

                if (prev[j] != INF) {
                    lichao.add(new Line(-c[j], prev[j]));
                }

                long x = p[i] + (long) k * t;

                long best = lichao.query(i - t);

                curr[i] = x * c[i] + best;
            }

            answer = Math.min(answer, curr[n]);
            prev = curr;
        }

        return answer;
    }
}
