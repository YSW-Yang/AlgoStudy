import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		int N = Integer.parseInt(st.nextToken());
		int M = Integer.parseInt(st.nextToken());
		boolean[] rowCovered  = new boolean[N];
		boolean[] colCovered  = new boolean[M];

		int rowCount = N;
		int colCount = M;
		for (int i = 0; i < N; i++) {
			String line = br.readLine();
			for (int j = 0; j < M; j++) {
				if (line.charAt(j) == 'X') {
					if (!rowCovered [i]) {
						rowCovered [i] = true;
						rowCount--;
					}
					if (!colCovered [j]) {
						colCovered [j] = true;
						colCount--;
					}
				}
			}
		}

		System.out.println(Math.max(rowCount, colCount));
	}
}