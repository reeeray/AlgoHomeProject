package leetcode.structures;

/**
 * User : Shein G.A.{@reeeray}
 * Date : 02.12.2026
 **/
public class DisjointSetUnion {

    private final int[] parent, rank;

    public DisjointSetUnion(final int n) {
        this.parent = new int[n];
        this.rank = new int[n];
        //each node, it's own parent
        for(int i = 0; i < n; i++) {
            parent[i] = i;
        }
    }

    //method which return parent of the n-th node
    public int find(final int n) {
        int index = n;
        while ( index != parent[index]) {
            index = parent[index] = parent[parent[index]];
        }
        return index;
    }

    public void union(int x, int y) {
        x = find(x);
        y = find(y);
        if (x == y) return;
        if (rank[x] < rank[y]) {
            int t = x;
            x = y;
            y = t;
        }
        parent[y] = x;  // lower tree goes under the higher one
        if (rank[x] == rank[y]) rank[x]++;
    }
}
