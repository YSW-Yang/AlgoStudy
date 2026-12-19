import java.io.*;

public class Main {
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		int T = Integer.parseInt(br.readLine());

		for (int i = 0; i < T; i++) {
			int N = Integer.parseInt(br.readLine());
			String s1 = br.readLine();
			String s2 = br.readLine();
			int wCount = 0;
			int bCount = 0;

			for (int j = 0; j < N; j++) {
				if (s1.charAt(j) != s2.charAt(j)) {
					if (s1.charAt(j) == 'W') {
						wCount++;
					} else {
						bCount++;
					}
				}
			}

			int result = Math.min(wCount, bCount) + Math.abs(wCount - bCount);
			sb.append(result).append('\n');
		}

		System.out.println(sb);
	}
}