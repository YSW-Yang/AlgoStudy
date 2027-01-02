import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int N = Integer.parseInt(br.readLine());
		StringBuilder sb = new StringBuilder();
		StringTokenizer st = new StringTokenizer(br.readLine());

		List<Integer> list = new ArrayList<>();
		for (int student = 1; student <= N; student++) {
			int num = Integer.parseInt(st.nextToken());

			list.add(list.size() - num, student);
		}

		for (int i = 0; i < N; i++) {
			sb.append(list.get(i)).append(' ');
		}

		System.out.println(sb);
	}
}