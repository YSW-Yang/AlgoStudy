import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		int M = Integer.parseInt(st.nextToken());
		int N = Integer.parseInt(st.nextToken());
		int H = Integer.parseInt(st.nextToken());
		int[][][] tomatos = new int[H][N][M];
		Queue<int[]> queue = new ArrayDeque<>();
		int[][] directions = { { 1, 0, 0 }, { -1, 0, 0 }, { 0, 1, 0 }, { 0, -1, 0 }, { 0, 0, 1 }, { 0, 0, -1 } };

		int zeroCount = 0;
		for (int i = 0; i < H; i++) {
			for (int j = 0; j < N; j++) {
				st = new StringTokenizer(br.readLine());
				for (int k = 0; k < M; k++) {
					tomatos[i][j][k] = Integer.parseInt(st.nextToken());
					if (tomatos[i][j][k] == 1) {
						queue.add(new int[] { i, j, k });
					} else if (tomatos[i][j][k] == 0) {
						zeroCount++;
					}
				}
			}
		}
		
		if(zeroCount == 0) {
			System.out.println(0);
			return;
		}

		int dayCount = -1;
		int changeCount = 0;
		while (!queue.isEmpty()) {
			int size = queue.size();
			dayCount++;
			while (size-- > 0) {
				int[] cur = queue.poll();
				int h = cur[0];
				int r = cur[1];
				int c = cur[2];

				for (int[] direction : directions) {
					int nh = h + direction[0];
					int nr = r + direction[1];
					int nc = c + direction[2];

					if (nh < 0 || nh >= H || nr < 0 || nr >= N || nc < 0 || nc >= M) {
						continue;
					}

					if (tomatos[nh][nr][nc] == 0) {
						queue.add(new int[] { nh, nr, nc });
						tomatos[nh][nr][nc] = 1;
						changeCount++;
					}
				}
			}
		}

		System.out.println(zeroCount == changeCount ? dayCount : -1);
	}
}