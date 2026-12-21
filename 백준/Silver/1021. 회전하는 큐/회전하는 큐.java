import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		int N = Integer.parseInt(st.nextToken());
		int M = Integer.parseInt(st.nextToken());
		Deque<Integer> dq = new ArrayDeque<>();
		for (int i = 1; i <= N; i++) {
			dq.add(i);
		}

		st = new StringTokenizer(br.readLine());
		int[] arr = new int[M];
		for (int i = 0; i < M; i++) {
			arr[i] = Integer.parseInt(st.nextToken());
		}

		int count = 0;
		for (int i = 0; i < M; i++) {
			int position = 0;
			for (int num : dq) {
				position++;
				if (arr[i] == num) {
					break;
				}
			}

			int size = dq.size();
			if (position - 1 <= size - position) {
				for (int j = 0; j < position - 1; j++) {
					dq.addLast(dq.pollFirst());
					count++;
				}
			} else {
				for (int j = 0; j < size - position + 1; j++) {
					dq.addFirst(dq.pollLast());
					count++;
				}
			}

			dq.pollFirst();
		}

		System.out.println(count);
	}
}