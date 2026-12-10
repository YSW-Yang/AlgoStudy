import java.io.*;
import java.util.*;

public class Main {
	private static int N;
	private static int M;
	private static int S;
	private static int T;
	private static List<int[]>[] roads;
	private static int Q;
	private static final int INF = 1_000_000_000;

	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		StringBuilder sb = new StringBuilder();
		N = Integer.parseInt(st.nextToken());
		M = Integer.parseInt(st.nextToken());
		S = Integer.parseInt(st.nextToken());
		T = Integer.parseInt(st.nextToken());

		roads = new ArrayList[N + 1];
		for (int i = 1; i <= N; i++) {
			roads[i] = new ArrayList<>();
		}

		for (int i = 0; i < M; i++) {
			st = new StringTokenizer(br.readLine());
			int from = Integer.parseInt(st.nextToken());
			int to = Integer.parseInt(st.nextToken());
			int cost = Integer.parseInt(st.nextToken());

			roads[from].add(new int[] { to, cost });
		}

		int[][] dist = new int[N + 1][N + 1];
		for (int i = 1; i <= N; i++) {
			dist[i] = dijkstra(i);
		}

		Q = Integer.parseInt(br.readLine());
		for (int i = 0; i < Q; i++) {
			int answer = dist[S][T];
			st = new StringTokenizer(br.readLine());
			int from1 = Integer.parseInt(st.nextToken());
			int to1 = Integer.parseInt(st.nextToken());
			int cost1 = Integer.parseInt(st.nextToken());
			int from2 = Integer.parseInt(st.nextToken());
			int to2 = Integer.parseInt(st.nextToken());
			int cost2 = Integer.parseInt(st.nextToken());

			if (dist[S][from1] != INF && dist[to1][T] != INF) {
				answer = Math.min(answer, dist[S][from1] + cost1 + dist[to1][T]);
			}
			if (dist[S][from2] != INF && dist[to2][T] != INF) {
				answer = Math.min(answer, dist[S][from2] + cost2 + dist[to2][T]);
			}
			if (dist[S][from1] != INF && dist[to1][from2] != INF && dist[to2][T] != INF) {
				answer = Math.min(answer, dist[S][from1] + cost1 + dist[to1][from2] + cost2 + dist[to2][T]);
			}
			if (dist[S][from2] != INF && dist[to2][from1] != INF && dist[to1][T] != INF) {
				answer = Math.min(answer, dist[S][from2] + cost2 + dist[to2][from1] + cost1 + dist[to1][T]);
			}

			sb.append(answer == INF ? -1 : answer).append('\n');
		}

		System.out.println(sb);
	}

	public static int[] dijkstra(int start) {
		PriorityQueue<int[]> pq = new PriorityQueue<>((cost1, cost2) -> Integer.compare(cost1[1], cost2[1]));
		int[] dist = new int[N + 1];
		Arrays.fill(dist, INF);
		pq.add(new int[] { start, 0 });
		dist[start] = 0;

		while (!pq.isEmpty()) {
			int[] info = pq.poll();
			int cur = info[0];
			int curCost = info[1];

			if (dist[cur] < curCost) {
				continue;
			}

			for (int[] road : roads[cur]) {
				int next = road[0];
				int nextCost = road[1];

				if (dist[next] > dist[cur] + nextCost) {
					dist[next] = dist[cur] + nextCost;
					pq.add(new int[] { next, dist[next] });
				}
			}
		}

		return dist;
	}
}