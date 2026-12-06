import java.util.*;

class Solution {

    Map<Integer, Stack<Integer>> graph = new HashMap<>();
    List<int[]> result = new ArrayList<>();

    public int[][] validArrangement(int[][] pairs) {

        Map<Integer, Integer> indegree = new HashMap<>();
        Map<Integer, Integer> outdegree = new HashMap<>();

        for (int[] pair : pairs) {

            int u = pair[0];
            int v = pair[1];

            graph.putIfAbsent(u, new Stack<>());
            graph.get(u).push(v);

            outdegree.put(u, outdegree.getOrDefault(u, 0) + 1);
            indegree.put(v, indegree.getOrDefault(v, 0) + 1);
        }

        int start = pairs[0][0];

        for (int node : outdegree.keySet()) {

            if (outdegree.get(node) - indegree.getOrDefault(node, 0) == 1) {
                start = node;
                break;
            }
        }

        dfs(start);

        Collections.reverse(result);

        return result.toArray(new int[result.size()][]);
    }

    void dfs(int node) {

        Stack<Integer> edges = graph.get(node);

        while (edges != null && !edges.isEmpty()) {

            int next = edges.pop();

            dfs(next);
            result.add(new int[]{node, next});
        }
    }
}