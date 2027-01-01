import java.io.*;

public class Main {
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int N = Integer.parseInt(br.readLine());
		StringBuilder sb = new StringBuilder();
		int[] counts = new int[26];

		for (int i = 0; i < N; i++) {
			String s = br.readLine();
			counts[s.charAt(0) - 'a']++;
		}

		for (int i = 0; i < 26; i++) {
			if (counts[i] >= 5) {
				sb.append((char) ('a' + i));
			}
		}

		System.out.println(sb.length() == 0 ? "PREDAJA" : sb);
	}
}