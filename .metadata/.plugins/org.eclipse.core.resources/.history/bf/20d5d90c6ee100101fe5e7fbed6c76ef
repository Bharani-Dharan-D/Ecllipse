package Review;

import java.util.*;

public class EdgeTask {
	public static void main(String[] args) {
		int g_nodes = 3;
		int k = 2;
		int[] g_from = { 1, 2, 3 };
		int[] g_to = { 2, 3, 1 };
		int[] g_weight = { 4, 5, 3 };
		System.out.println(Result.getMinMaxLatency(g_nodes, g_from, g_to, g_weight, k));
	}
}

class Result {

	static class Edge {
		int u, v;
		int w;

		Edge(int u, int v, int w) {
			this.u = u;
			this.v = v;
			this.w = w;
		}
	}

	static class DSU {
		int parent[], rank[];

		DSU(int n) {
			parent = new int[n + 1];
			rank = new int[n + 1];
			for (int i = 1; i <= n; i++)
				parent[i] = i;
		}

		int find(int x) {
			if (parent[x] != x)
				parent[x] = find(parent[x]);
			return parent[x];
		}

		boolean union(int a, int b) {
			a = find(a);
			b = find(b);
			if (a == b)
				return false;
			if (rank[a] < rank[b])
				parent[a] = b;
			else if (rank[b] < rank[a])
				parent[b] = a;
			else {
				parent[b] = a;
				rank[a]++;
			}
			return true;
		}
	}

	public static int getMinMaxLatency(int g_nodes, int[] g_from, int[] g_to, int[] g_weight, int k) {
		int m = g_from.length;

		List<Edge> edges = new ArrayList<>();
		for (int i = 0; i < m; i++) {
			edges.add(new Edge(g_from[i], g_to[i], g_weight[i]));
		}

		// Step 1: Sort by weight
		edges.sort((a, b) -> a.w - b.w);

		// Step 2: Build MST
		DSU dsu = new DSU(g_nodes);
		List<Integer> mstWeights = new ArrayList<>();

		for (Edge e : edges) {
			if (dsu.union(e.u, e.v)) {
				mstWeights.add(e.w);
			}
		}

		// Step 3: sort MST edges in descending order
		mstWeights.sort(Collections.reverseOrder());

		// If k = 1, no splitting
		if (k == 1)
			return mstWeights.get(0);

		// Step 4: answer is kth largest edge
		return mstWeights.get(k - 1);
	}
}
