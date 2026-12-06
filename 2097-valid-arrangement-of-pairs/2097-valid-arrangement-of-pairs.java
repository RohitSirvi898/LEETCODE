class Solution {
    public int[][] validArrangement(int[][] pairs) {
         Map<Integer, Deque<Integer>> adj = new HashMap<>();
        Map<Integer, Integer> degree = new HashMap<>();

        for (int[] p : pairs) {
            adj.computeIfAbsent(p[0], k -> new ArrayDeque<>()).add(p[1]);
            degree.put(p[0], degree.getOrDefault(p[0], 0) + 1);
            degree.put(p[1], degree.getOrDefault(p[1], 0) - 1);
        }

        int start = pairs[0][0];
        for (int node : degree.keySet()) {
            if (degree.get(node) == 1) {
                start = node;
                break;
            }
        }

        Deque<Integer> st = new ArrayDeque<>();
        int[][] ans = new int[pairs.length][2];
        int i = pairs.length - 1;

        st.push(start);

        while (!st.isEmpty()) {
            int curr = st.peek();

            if (adj.containsKey(curr) && !adj.get(curr).isEmpty()) {
                st.push(adj.get(curr).pollLast());
            } else {
                int v = st.pop();
                if (!st.isEmpty()) {
                    ans[i][0] = st.peek();
                    ans[i][1] = v;
                    i--;
                }
            }
        }

        return ans;
    }
}