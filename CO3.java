import java.util.*;

class UnionFind {
    int[] parent;
    int[] rank;

    UnionFind(int n) {
        parent = new int[n];
        rank = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
            rank[i] = 0;
        }
    }

    int find(int x) {
        if (parent[x] != x)
            parent[x] = find(parent[x]);

        return parent[x];
    }

    boolean union(int x, int y) {
        int rx = find(x);
        int ry = find(y);

        if (rx == ry)
            return false;

        if (rank[rx] < rank[ry]) {
            parent[rx] = ry;
        } else if (rank[rx] > rank[ry]) {
            parent[ry] = rx;
        } else {
            parent[ry] = rx;
            rank[rx]++;
        }

        return true;
    }
}

public class KruskalMST {

    static List<int[]> kruskal(int n, int[][] edges) {

        Arrays.sort(edges, Comparator.comparingInt(e -> e[0]));

        UnionFind uf = new UnionFind(n);

        List<int[]> mst = new ArrayList<>();

        for (int[] e : edges) {

            int weight = e[0];
            int u = e[1];
            int v = e[2];

            if (uf.union(u, v)) {
                mst.add(e);
            }

            if (mst.size() == n - 1)
                break;
        }

        return mst;
    }

    public static void main(String[] args) {

        int n = 7;

        int[][] edges = {
            {4, 0, 1},
            {5, 0, 2},
            {6, 1, 2},
            {7, 1, 3},
            {8, 2, 3},
            {9, 2, 4},
            {10, 3, 4},
            {11, 4, 5},
            {12, 5, 6}
        };

        List<int[]> mst = kruskal(n, edges);

        int totalCost = 0;

        System.out.println("MST Edges:");

        for (int[] e : mst) {
            System.out.println(
                e[1] + " - " + e[2] + " : " + e[0]
            );
            totalCost += e[0];
        }

        System.out.println("Total Cost = " + totalCost);
    }
}
