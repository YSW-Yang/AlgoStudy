import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int N = Integer.parseInt(br.readLine());
		HashMap<String, Integer> hashmap = new HashMap<>();

		for (int i = 0; i < N; i++) {
			StringTokenizer st = new StringTokenizer(br.readLine());
			String fruit = st.nextToken();
			int count = Integer.parseInt(st.nextToken());

			hashmap.put(fruit, hashmap.getOrDefault(fruit, 0) + count);
		}

		for (int count : hashmap.values()) {
			if (count == 5) {
				System.out.println("YES");
				return;
			}
		}

		System.out.println("NO");
	}
}