import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		int P = Integer.parseInt(st.nextToken());
		int C = Integer.parseInt(st.nextToken());
		int N = Integer.parseInt(st.nextToken());

		List<Integer>[] graph = new ArrayList[P + 1];
		for (int i = 1; i <= P; i++) {
			graph[i] = new ArrayList<>();
		}

		for (int i = 0; i < C; i++) {
			st = new StringTokenizer(br.readLine());
			int from = Integer.parseInt(st.nextToken());
			int to = Integer.parseInt(st.nextToken());
			graph[from].add(to);
			graph[to].add(from);
		}

		boolean[] blocked = new boolean[P + 1];
		for (int i = 0; i < N; i++) {
			int report = Integer.parseInt(br.readLine());
			blocked[report] = true;

			for (int next : graph[report]) {
				blocked[next] = true;
			}
		}

		Queue<Integer> queue = new ArrayDeque<>();
		boolean[] visited = new boolean[P + 1];
		queue.add(1);
		visited[1] = true;
		int count = 1;
		while (!queue.isEmpty()) {
			int cur = queue.poll();

			for (int next : graph[cur]) {
				if (blocked[next] || visited[next]) {
					continue;
				}

				queue.add(next);
				visited[next] = true;
				count++;
			}
		}

		System.out.println(P - count);
	}
}