import java.io.*;
import java.math.*;

public class Main {
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		for (int testCase = 0; testCase < 3; testCase++) {
			int N = Integer.parseInt(br.readLine());
			BigInteger sum = BigInteger.ZERO;
			for (int i = 0; i < N; i++) {
				sum = sum.add(new BigInteger(br.readLine()));
			}

			if (sum.signum() == 0) {
				sb.append(0);
			} else if (sum.signum() > 0) {
				sb.append('+');
			} else {
				sb.append('-');
			}
			sb.append('\n');
		}

		System.out.println(sb);
	}
}