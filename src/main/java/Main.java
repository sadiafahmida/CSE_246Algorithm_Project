import java.util.*;

/** Demonstrations and reference implementations for the CSE-246 algorithm project. */
public class Main {
    static final long INF = Long.MAX_VALUE / 4;

    // 1. Linear Search: O(n)
    static int linearSearch(int[] a, int x) {
        for (int i = 0; i < a.length; i++) if (a[i] == x) return i;
        return -1;
    }

    // 2. Binary Search: O(log n); input must be sorted.
    static int binarySearch(int[] a, int x) {
        int lo = 0, hi = a.length - 1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (a[mid] == x) return mid;
            if (a[mid] < x) lo = mid + 1; else hi = mid - 1;
        }
        return -1;
    }

    // 3. Merge Sort: O(n log n)
    static void mergeSort(int[] a) { if (a.length > 1) mergeSort(a, 0, a.length - 1); }
    static void mergeSort(int[] a, int l, int r) {
        if (l >= r) return;
        int m = l + (r - l) / 2;
        mergeSort(a, l, m); mergeSort(a, m + 1, r);
        int[] t = new int[r - l + 1]; int i = l, j = m + 1, k = 0;
        while (i <= m && j <= r) t[k++] = a[i] <= a[j] ? a[i++] : a[j++];
        while (i <= m) t[k++] = a[i++];
        while (j <= r) t[k++] = a[j++];
        System.arraycopy(t, 0, a, l, t.length);
    }

    // 4. Quick Sort: average O(n log n), worst O(n^2)
    static void quickSort(int[] a) { quickSort(a, 0, a.length - 1); }
    static void quickSort(int[] a, int lo, int hi) {
        if (lo >= hi) return;
        int p = partition(a, lo, hi);
        quickSort(a, lo, p - 1); quickSort(a, p + 1, hi);
    }
    static int partition(int[] a, int lo, int hi) {
        int pivot = a[hi], i = lo - 1;
        for (int j = lo; j < hi; j++) if (a[j] <= pivot) {
            i++; int t = a[i]; a[i] = a[j]; a[j] = t;
        }
        int t = a[i + 1]; a[i + 1] = a[hi]; a[hi] = t;
        return i + 1;
    }

    // 5. Naive recursive Fibonacci: exponential time, O(n) stack.
    static long fibonacci(int n) {
        if (n < 0) throw new IllegalArgumentException("n must be >= 0");
        if (n <= 1) return n;
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    // 6. 0/1 Knapsack: O(nW) time and space.
    static int knapsack(int capacity, int[] wt, int[] val) {
        if (capacity < 0 || wt.length != val.length) throw new IllegalArgumentException();
        int n = wt.length; int[][] dp = new int[n + 1][capacity + 1];
        for (int i = 1; i <= n; i++) for (int w = 0; w <= capacity; w++) {
            dp[i][w] = dp[i - 1][w];
            if (wt[i - 1] <= w)
                dp[i][w] = Math.max(dp[i][w], dp[i - 1][w - wt[i - 1]] + val[i - 1]);
        }
        return dp[n][capacity];
    }

    record Edge(int to, int weight) {}
    static List<List<Edge>> graph(int n, int[][] edges, boolean directed) {
        List<List<Edge>> g = new ArrayList<>();
        for (int i = 0; i < n; i++) g.add(new ArrayList<>());
        for (int[] e : edges) {
            g.get(e[0]).add(new Edge(e[1], e[2]));
            if (!directed) g.get(e[1]).add(new Edge(e[0], e[2]));
        }
        return g;
    }

    // 7. Breadth-First Search: O(V+E)
    static List<Integer> bfs(List<List<Edge>> g, int src) {
        boolean[] seen = new boolean[g.size()]; Queue<Integer> q = new ArrayDeque<>();
        List<Integer> order = new ArrayList<>(); seen[src] = true; q.add(src);
        while (!q.isEmpty()) {
            int u = q.remove(); order.add(u);
            for (Edge e : g.get(u)) if (!seen[e.to]) { seen[e.to] = true; q.add(e.to); }
        }
        return order;
    }

    // 8. Dijkstra: adjacency list + priority queue; non-negative weights only.
    static long[] dijkstra(List<List<Edge>> g, int src) {
        long[] d = new long[g.size()]; Arrays.fill(d, INF); d[src] = 0;
        PriorityQueue<long[]> pq = new PriorityQueue<>(Comparator.comparingLong(x -> x[1]));
        pq.add(new long[]{src, 0});
        while (!pq.isEmpty()) {
            long[] cur = pq.poll(); int u = (int)cur[0];
            if (cur[1] != d[u]) continue;
            for (Edge e : g.get(u)) {
                if (e.weight < 0) throw new IllegalArgumentException("Negative edge");
                long nd = d[u] + e.weight;
                if (nd < d[e.to]) { d[e.to] = nd; pq.add(new long[]{e.to, nd}); }
            }
        }
        return d;
    }

    // 9. Prim MST for a connected undirected graph: O(E log V).
    static long prim(List<List<Edge>> g, int start) {
        boolean[] used = new boolean[g.size()];
        PriorityQueue<long[]> pq = new PriorityQueue<>(Comparator.comparingLong(x -> x[2]));
        pq.add(new long[]{-1, start, 0}); long total = 0; int count = 0;
        while (!pq.isEmpty()) {
            long[] x = pq.poll(); int parent = (int)x[0], u = (int)x[1];
            if (used[u]) continue;
            used[u] = true; count++;
            if (parent != -1) total += x[2];
            for (Edge e : g.get(u)) if (!used[e.to]) pq.add(new long[]{u, e.to, e.weight});
        }
        if (count != g.size()) throw new IllegalArgumentException("Graph is disconnected");
        return total;
    }

    // 10. Floyd-Warshall: O(V^3), matrix uses INF for absent edges.
    static long[][] floydWarshall(long[][] input) {
        int n = input.length; long[][] d = new long[n][n];
        for (int i = 0; i < n; i++) d[i] = input[i].clone();
        for (int k = 0; k < n; k++) for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                if (d[i][k] < INF && d[k][j] < INF)
                    d[i][j] = Math.min(d[i][j], d[i][k] + d[k][j]);
        return d;
    }

    // 11. TSP brute force: factorial route enumeration; city 0 is fixed as start.
    static long tspBruteForce(long[][] d) {
        boolean[] used = new boolean[d.length]; used[0] = true;
        return tspDfs(d, 0, 1, 0, used);
    }
    static long tspDfs(long[][] d, int at, int count, long cost, boolean[] used) {
        if (count == d.length) return cost + d[at][0];
        long best = INF;
        for (int v = 1; v < d.length; v++) if (!used[v]) {
            used[v] = true; best = Math.min(best, tspDfs(d, v, count + 1, cost + d[at][v], used));
            used[v] = false;
        }
        return best;
    }

    // 12. Held-Karp TSP: O(n^2 * 2^n) time, O(n * 2^n) space.
    static long heldKarp(long[][] d) {
        int n = d.length;
        if (n > 20) throw new IllegalArgumentException("Use n <= 20 for this implementation");
        if (n == 1) return 0;
        int states = 1 << n; long[][] dp = new long[states][n];
        for (long[] row : dp) Arrays.fill(row, INF);
        dp[1][0] = 0;
        for (int mask = 1; mask < states; mask++) {
            if ((mask & 1) == 0) continue;
            for (int last = 0; last < n; last++) if ((mask & (1 << last)) != 0 && dp[mask][last] < INF)
                for (int next = 1; next < n; next++) if ((mask & (1 << next)) == 0) {
                    int nm = mask | (1 << next);
                    dp[nm][next] = Math.min(dp[nm][next], dp[mask][last] + d[last][next]);
                }
        }
        long ans = INF;
        for (int last = 1; last < n; last++) ans = Math.min(ans, dp[states - 1][last] + d[last][0]);
        return ans;
    }

    public static void main(String[] args) {
        int[] a = {9, 3, 7, 1, 8, 2};
        System.out.println("CSE-246 Algorithm Analysis Demo");
        System.out.println("Linear search for 7: " + linearSearch(a, 7));
        int[] sorted = a.clone(); mergeSort(sorted);
        System.out.println("Merge sort: " + Arrays.toString(sorted));
        System.out.println("Binary search for 7: " + binarySearch(sorted, 7));
        int[] q = a.clone(); quickSort(q);
        System.out.println("Quick sort: " + Arrays.toString(q));
        System.out.println("Fibonacci(10): " + fibonacci(10));
        System.out.println("Knapsack result: " + knapsack(7, new int[]{1,3,4,5}, new int[]{1,4,5,7}));

        int[][] edges = {{0,1,4},{0,2,1},{2,1,2},{1,3,1},{2,3,5},{3,4,3}};
        List<List<Edge>> g = graph(5, edges, false);
        System.out.println("BFS: " + bfs(g, 0));
        System.out.println("Dijkstra: " + Arrays.toString(dijkstra(g, 0)));
        System.out.println("Prim MST weight: " + prim(g, 0));

        long[][] dist = {{0,10,15,20},{10,0,35,25},{15,35,0,30},{20,25,30,0}};
        System.out.println("TSP brute force: " + tspBruteForce(dist));
        System.out.println("TSP Held-Karp: " + heldKarp(dist));
        System.out.println("Floyd-Warshall is available as floydWarshall(matrix).");
    }
}
