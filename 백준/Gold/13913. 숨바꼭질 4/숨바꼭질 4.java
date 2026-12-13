import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		int N = Integer.parseInt(st.nextToken());
		int K = Integer.parseInt(st.nextToken());
		Queue<Integer> queue = new ArrayDeque<>();
		int maxLimit = 100_000;
		int[] parents = new int[maxLimit + 1];
		Arrays.fill(parents, -1);
		queue.add(N);
		parents[N] = -2;

		int count = 0;
		while (!queue.isEmpty()) {
			int size = queue.size();
			while (size-- > 0) {
				int cur = queue.poll();

				if (cur == K) {
					StringBuilder sb = new StringBuilder();
					List<Integer> paths = new ArrayList<>();
					for (int i = cur; i != -2; i = parents[i]) {
						paths.add(i);
					}
					Collections.reverse(paths);

					sb.append(count).append('\n');
					for (int path : paths) {
						sb.append(path).append(' ');
					}

					System.out.println(sb);
					return;
				}

				if (cur + 1 <= maxLimit && parents[cur + 1] == -1) {
					queue.add(cur + 1);
					parents[cur + 1] = cur;
				}

				if (cur - 1 >= 0 && parents[cur - 1] == -1) {
					queue.add(cur - 1);
					parents[cur - 1] = cur;
				}

				if (cur * 2 <= maxLimit && parents[cur * 2] == -1) {
					queue.add(cur * 2);
					parents[cur * 2] = cur;
				}
			}
			count++;
		}
	}
}