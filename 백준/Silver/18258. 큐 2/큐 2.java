import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		int N = Integer.parseInt(br.readLine());
		Deque<Integer> dq = new ArrayDeque<>();

		for (int i = 0; i < N; i++) {
			StringTokenizer st = new StringTokenizer(br.readLine());
			String comand = st.nextToken();
			if (comand.equals("push")) {
				dq.add(Integer.parseInt(st.nextToken()));
			} else if (comand.equals("pop")) {
				sb.append(dq.isEmpty() ? -1 : dq.pollFirst()).append('\n');
			} else if (comand.equals("size")) {
				sb.append(dq.size()).append('\n');
			} else if (comand.equals("empty")) {
				sb.append(dq.isEmpty() ? 1 : 0).append('\n');
			} else if (comand.equals("front")) {
				sb.append(dq.isEmpty() ? -1 : dq.peekFirst()).append('\n');
			} else if (comand.equals("back")) {
				sb.append(dq.isEmpty() ? -1 : dq.peekLast()).append('\n');
			}
		}

		System.out.println(sb);
	}
}