
class Solution {

    int[] parent;

    public int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    public void union(int a, int b) {
        int rootA = find(a);
        int rootB = find(b);

        if (rootA != rootB) {
            parent[rootA] = rootB;
        }
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {

        parent = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] ans = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {

            int u = requests[i][0];
            int v = requests[i][1];

            int rootU = find(u);
            int rootV = find(v);

            boolean valid = true;

            // Check all restrictions
            for (int j = 0; j < restrictions.length; j++) {

                int x = restrictions[j][0];
                int y = restrictions[j][1];

                int rootX = find(x);
                int rootY = find(y);

                // Will merging u and v violate restriction?
                if ((rootU == rootX && rootV == rootY) ||
                    (rootU == rootY && rootV == rootX)) {

                    valid = false;
                    break;
                }
            }

            if (valid) {
                union(u, v);
                ans[i] = true;
            } else {
                ans[i] = false;
            }
        }

        return ans;
    }
}
