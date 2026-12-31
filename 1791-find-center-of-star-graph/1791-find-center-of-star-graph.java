class Solution {

    public int findCenter(int[][] edges) {
        Map<Integer, Integer> mp = new HashMap<>();

        for (int[] edge : edges) {
            mp.put(edge[0], mp.getOrDefault(edge[0], 0) + 1);
            mp.put(edge[1], mp.getOrDefault(edge[1], 0) + 1);
        }

        for (int node : mp.keySet()) {
            if (mp.get(node) == edges.length) {
                return node;
            }
        }

        return -1;
    }
}