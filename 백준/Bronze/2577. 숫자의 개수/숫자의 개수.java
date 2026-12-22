import java.io.*;

public class Main {
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		int A = Integer.parseInt(br.readLine());
		int B = Integer.parseInt(br.readLine());
		int C = Integer.parseInt(br.readLine());
		int result = A * B * C;
		int[] digitCounts = new int[10];

		while (result > 0) {
			int digit = result % 10;
			digitCounts[digit]++;
			result /= 10;
		}

		for (int num : digitCounts) {
			sb.append(num).append('\n');
		}

		System.out.println(sb);
	}
}