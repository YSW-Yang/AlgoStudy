import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int N = Integer.parseInt(br.readLine());
		int[] counts = new int[4];

		for (int i = 0; i < N; i++) {
			StringTokenizer st = new StringTokenizer(br.readLine());
			String fruit = st.nextToken();
			int count = Integer.parseInt(st.nextToken());

			if (fruit.equals("STRAWBERRY")) {
				counts[0] += count;
			} else if (fruit.equals("BANANA")) {
				counts[1] += count;
			} else if (fruit.equals("LIME")) {
				counts[2] += count;
			} else if (fruit.equals("PLUM")) {
				counts[3] += count;
			}
		}

		for (int i = 0; i < 4; i++) {
			if (counts[i] == 5) {
				System.out.println("YES");
				return;
			}
		}

		System.out.println("NO");
	}
}