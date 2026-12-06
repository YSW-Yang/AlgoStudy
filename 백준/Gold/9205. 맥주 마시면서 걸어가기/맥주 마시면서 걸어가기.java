import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int T = Integer.parseInt(br.readLine());
		StringBuilder sb = new StringBuilder();

		for (int testCase = 0; testCase < T; testCase++) {
			int n = Integer.parseInt(br.readLine());
			StringTokenizer st = new StringTokenizer(br.readLine());
			int sr = Integer.parseInt(st.nextToken());
			int sc = Integer.parseInt(st.nextToken());
			int er = 0;
			int ec = 0;

			List<int[]> list = new ArrayList<>();
			for (int i = 0; i <= n; i++) {
				st = new StringTokenizer(br.readLine());
				int r = Integer.parseInt(st.nextToken()) - sr;
				int c = Integer.parseInt(st.nextToken()) - sc;
				list.add(new int[] { r, c });

				if (i == n) {
					er = r;
					ec = c;
				}
			}

			sb.append(bfs(er, ec, list) ? "happy" : "sad").append('\n');
		}

		System.out.println(sb);
	}

	public static boolean bfs(int er, int ec, List<int[]> list) {
		Queue<int[]> queue = new ArrayDeque<>();
		boolean[] visited = new boolean[list.size()];

		queue.add(new int[] { 0, 0 });
		while (!queue.isEmpty()) {
			int[] cur = queue.poll();
			int row = cur[0];
			int col = cur[1];

			if (row == er && col == ec) {
				return true;
			}

			for (int i = 0; i < list.size(); i++) {
				if (visited[i]) {
					continue;
				}

				int nr = list.get(i)[0];
				int nc = list.get(i)[1];
				if (Math.abs(row - nr) + Math.abs(col - nc) <= 1000) {
					queue.add(new int[] { nr, nc });
					visited[i] = true;
				}
			}
		}

		return false;
	}
}
