import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int T = Integer.parseInt(br.readLine());
		int[] cost = { 6, 2, 5, 5, 4, 5, 6, 3, 7, 6 };
		String[] dp = new String[101];
		Arrays.fill(dp, null);

		dp[0] = "";

		for (int i = 1; i <= 100; i++) {
			for (int d = 0; d <= 9; d++) {
				if (i < cost[d])
					continue;

				String prev = dp[i - cost[d]];

				if (prev == null)
					continue;
				if (prev.isEmpty() && d == 0)
					continue;

				String candidate = prev + d;

				if (dp[i] == null || candidate.length() < dp[i].length()
						|| (candidate.length() == dp[i].length() && candidate.compareTo(dp[i]) < 0)) {
					dp[i] = candidate;
				}
			}
		}

		StringBuilder sb = new StringBuilder();
		for (int testCase = 0; testCase < T; testCase++) {
			int n = Integer.parseInt(br.readLine());
			StringBuilder min = new StringBuilder();
			StringBuilder max = new StringBuilder();

			min.append(dp[n]);
			int count = 0;
			if (n % 2 == 0) {
				count = n / 2;
				while (count-- > 0) {
					max.append(1);
				}
			} else {
				count = n / 2 - 1;
				max.append(7);
				while (count-- > 0) {
					max.append(1);
				}
			}
			sb.append(min).append(' ').append(max).append('\n');
		}

		System.out.println(sb);
	}
}
