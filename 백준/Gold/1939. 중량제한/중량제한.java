import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		int N = Integer.parseInt(st.nextToken());
		int M = Integer.parseInt(st.nextToken());
		PriorityQueue<int[]> pq = new PriorityQueue<>((c1, c2) -> Integer.compare(c2[1], c1[1]));
		List<int[]>[] edges = new ArrayList[N + 1];
		int[] dist = new int[N + 1];

		for (int i = 1; i <= N; i++) {
			edges[i] = new ArrayList<>();
		}

		for (int i = 0; i < M; i++) {
			st = new StringTokenizer(br.readLine());
			int from = Integer.parseInt(st.nextToken());
			int to = Integer.parseInt(st.nextToken());
			int cost = Integer.parseInt(st.nextToken());

			edges[from].add(new int[] { to, cost });
			edges[to].add(new int[] { from, cost });
		}
		st = new StringTokenizer(br.readLine());
		int start = Integer.parseInt(st.nextToken());
		int target = Integer.parseInt(st.nextToken());
		pq.add(new int[] { start, Integer.MAX_VALUE });
		dist[start] = Integer.MAX_VALUE;

		while (!pq.isEmpty()) {
			int[] cur = pq.poll();
			int node = cur[0];
			int cost = cur[1];

			if (dist[node] > cost) {
				continue;
			}
			
			if (node == target) {
		        System.out.println(cost);
		        return;
		    }

			for (int[] edge : edges[node]) {
				int next = edge[0];
				int nextCost = edge[1];

				if (dist[next] < Math.min(dist[node], nextCost)) {
					dist[next] = Math.min(dist[node], nextCost);
					pq.add(new int[] { next, dist[next] });
				}
			}
		}
	}
}