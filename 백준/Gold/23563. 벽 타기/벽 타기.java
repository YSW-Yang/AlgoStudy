import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		int H = Integer.parseInt(st.nextToken());
		int W = Integer.parseInt(st.nextToken());
		char[][] map = new char[H][W];

		Deque<int[]> deque = new ArrayDeque<>();
		int[][] directions = { { -1, 0 }, { 0, 1 }, { 1, 0 }, { 0, -1 } };
		boolean[][] nearWall = new boolean[H][W];
		int[][] times = new int[H][W];
		for (int i = 0; i < H; i++) {
			Arrays.fill(times[i], Integer.MAX_VALUE);
		}

		int[] E = new int[2];
		for (int i = 0; i < H; i++) {
			String s = br.readLine();
			for (int j = 0; j < W; j++) {
				map[i][j] = s.charAt(j);
				if (map[i][j] == 'S') {
					deque.add(new int[] { i, j, 0 });
					times[i][j] = 0;
				} else if (map[i][j] == 'E') {
					E[0] = i;
					E[1] = j;
				}
			}
		}

		for (int i = 0; i < H; i++) {
			for (int j = 0; j < W; j++) {
				if (map[i][j] == '#') {
					continue;
				}

				for (int[] direction : directions) {
					int nr = i + direction[0];
					int nc = j + direction[1];

					if (nr < 0 || nr >= H || nc < 0 || nc >= W) {
						continue;
					}

					if (map[nr][nc] == '#') {
						nearWall[i][j] = true;
						break;
					}
				}
			}
		}

		while (!deque.isEmpty()) {
			int[] cur = deque.poll();
			int r = cur[0];
			int c = cur[1];

			if (cur[2] != times[r][c]) {
				continue;
			}

			for (int[] direction : directions) {
				int nr = r + direction[0];
				int nc = c + direction[1];

				if (nr < 0 || nr >= H || nc < 0 || nc >= W || map[nr][nc] == '#') {
					continue;
				}

				int cost = (nearWall[r][c] && nearWall[nr][nc]) ? 0 : 1;
				int nextTime = times[r][c] + cost;

				if (nextTime < times[nr][nc]) {
					times[nr][nc] = nextTime;
					if (cost == 0) {
						deque.addFirst(new int[] { nr, nc, nextTime });
					} else {
						deque.addLast(new int[] { nr, nc, nextTime });
					}

				}
			}
		}

		System.out.println(times[E[0]][E[1]]);
	}
}