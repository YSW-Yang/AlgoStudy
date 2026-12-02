import java.io.*;
import java.util.*;

public class Main {
	private static int N;
	private static int M;
	private static int[][] origin;

	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		N = Integer.parseInt(st.nextToken());
		M = Integer.parseInt(st.nextToken());
		origin = new int[N][M];
		for (int i = 0; i < N; i++) {
			st = new StringTokenizer(br.readLine());
			for (int j = 0; j < M; j++) {
				origin[i][j] = Integer.parseInt(st.nextToken());
			}
		}

		int max = 0;
		for (int i = 0; i < N; i++) {
			for (int j = 0; j < M; j++) {
				if (origin[i][j] != 0) {
					continue;
				}

				for (int i2 = 0; i2 < N; i2++) {
					for (int j2 = 0; j2 < M; j2++) {
						if (origin[i2][j2] != 0) {
							continue;
						}
						if (i == i2 && j == j2) {
							continue;
						}

						for (int i3 = 0; i3 < N; i3++) {
							for (int j3 = 0; j3 < M; j3++) {
								if (origin[i3][j3] != 0) {
									continue;
								}
								if ((i == i3 && j == j3) || (i2 == i3 && j2 == j3)) {
									continue;
								}

								max = Math.max(max, bfs(i, j, i2, j2, i3, j3));
							}
						}
					}
				}
			}
		}

		System.out.println(max);
	}

	public static int bfs(int r1, int c1, int r2, int c2, int r3, int c3) {
		int[][] copy = new int[N][M];
		Queue<int[]> queue = new ArrayDeque<>();
		boolean[][] visited = new boolean[N][M];
		int[][] directions = { { -1, 0 }, { 0, 1 }, { 1, 0 }, { 0, -1 } };

		for (int i = 0; i < N; i++) {
			for (int j = 0; j < M; j++) {
				copy[i][j] = origin[i][j];
				if (copy[i][j] == 2) {
					queue.add(new int[] { i, j });
					visited[i][j] = true;
				}
			}
		}

		copy[r1][c1] = 1;
		copy[r2][c2] = 1;
		copy[r3][c3] = 1;

		while (!queue.isEmpty()) {
			int[] cur = queue.poll();
			int r = cur[0];
			int c = cur[1];

			for (int[] direction : directions) {
				int nr = r + direction[0];
				int nc = c + direction[1];

				if (nr < 0 || nr >= N || nc < 0 || nc >= M) {
					continue;
				}

				if (!visited[nr][nc] && copy[nr][nc] == 0) {
					copy[nr][nc] = 2;
					queue.add(new int[] { nr, nc });
					visited[nr][nc] = true;
				}
			}
		}

		int count = 0;
		for (int i = 0; i < N; i++) {
			for (int j = 0; j < M; j++) {
				if (copy[i][j] == 0) {
					count++;
				}
			}
		}

		return count;
	}
}