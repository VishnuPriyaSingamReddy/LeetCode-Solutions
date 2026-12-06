
class Solution {
    List<Integer> path = new ArrayList<>();
    Map<Integer, Stack<Integer>> map = new HashMap<>();

    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Integer> in = new HashMap<>();
        Map<Integer, Integer> out = new HashMap<>();

        for (int[] p : pairs) {
            map.computeIfAbsent(p[0], k -> new Stack<>()).push(p[1]);

            out.put(p[0], out.getOrDefault(p[0], 0) + 1);
            in.put(p[1], in.getOrDefault(p[1], 0) + 1);
        }

        int start = pairs[0][0];

        for (int node : out.keySet()) {
            if (out.get(node) - in.getOrDefault(node, 0) == 1) {
                start = node;
                break;
            }
        }

        dfs(start);

        Collections.reverse(path);

        int[][] ans = new int[pairs.length][2];

        for (int i = 0; i < pairs.length; i++) {
            ans[i][0] = path.get(i);
            ans[i][1] = path.get(i + 1);
        }

        return ans;
    }

    void dfs(int node) {
        Stack<Integer> st = map.get(node);

        while (st != null && !st.isEmpty()) {
            int next = st.pop();
            dfs(next);
        }

        path.add(node);
    }
}
