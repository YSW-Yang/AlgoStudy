import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		String S = br.readLine();
		String T = br.readLine();
		Deque<Character> deque = new ArrayDeque<>();
		for (int i = 0; i < T.length(); i++) {
			deque.add(T.charAt(i));
		}

		boolean reverse = false;
		while (deque.size() > S.length()) {
			char last;

			if (!reverse) {
				last = deque.removeLast();
			} else {
				last = deque.removeFirst();
			}

			if (last == 'B') {
				reverse = !reverse;
			}
		}

		while (!deque.isEmpty()) {
			sb.append(reverse ? deque.pollLast() : deque.pollFirst());
		}

		System.out.println(S.equals(sb.toString()) ? 1 : 0);
	}
}