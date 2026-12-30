import java.io.*;

public class Main {
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int N = Integer.parseInt(br.readLine());
		int[] heights = new int[N];
		for (int i = 0; i < N; i++) {
			heights[i] = Integer.parseInt(br.readLine());
		}

		int maxHeight = 0;
		int count = 0;
		for (int i = N - 1; i >= 0; i--) {
			if (maxHeight < heights[i]) {
				maxHeight = heights[i];
				count++;
			}
		}

		System.out.println(count);
	}
}