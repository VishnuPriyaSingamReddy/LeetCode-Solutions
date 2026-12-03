
class Solution {
    public int[] sortItems(int n, int m, int[] group,
                           List<List<Integer>> beforeItems) {

        // Assign unique groups to ungrouped items
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        int total = m;

        List<List<Integer>> itemGraph = new ArrayList<>();
        List<List<Integer>> groupGraph = new ArrayList<>();

        for (int i = 0; i < n; i++)
            itemGraph.add(new ArrayList<>());

        for (int i = 0; i < total; i++)
            groupGraph.add(new ArrayList<>());

        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[total];

        // Build both graphs
        for (int i = 0; i < n; i++) {
            for (int prev : beforeItems.get(i)) {

                itemGraph.get(prev).add(i);
                itemIndegree[i]++;

                if (group[prev] != group[i]) {
                    groupGraph.get(group[prev]).add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        // Topological sort of items
        List<Integer> itemOrder = topoSort(itemGraph, itemIndegree);

        if (itemOrder.size() != n)
            return new int[0];

        // Topological sort of groups
        List<Integer> groupOrder = topoSort(groupGraph, groupIndegree);

        if (groupOrder.size() != total)
            return new int[0];

        // Store items according to their groups
        Map<Integer, List<Integer>> map = new HashMap<>();

        for (int item : itemOrder) {
            map.putIfAbsent(group[item], new ArrayList<>());
            map.get(group[item]).add(item);
        }

        // Build final answer
        List<Integer> ans = new ArrayList<>();

        for (int g : groupOrder) {
            if (map.containsKey(g)) {
                ans.addAll(map.get(g));
            }
        }

        return ans.stream().mapToInt(Integer::intValue).toArray();
    }

    List<Integer> topoSort(List<List<Integer>> graph, int[] indegree) {
        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < indegree.length; i++) {
            if (indegree[i] == 0)
                q.add(i);
        }

        List<Integer> result = new ArrayList<>();

        while (!q.isEmpty()) {
            int node = q.poll();
            result.add(node);

            for (int next : graph.get(node)) {
                indegree[next]--;

                if (indegree[next] == 0)
                    q.add(next);
            }
        }

        return result;
    }
}
