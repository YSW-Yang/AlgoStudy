import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		String S = br.readLine();
		String T = br.readLine();
		List<Character> list = new ArrayList<>();
		for (int i = 0; i < T.length(); i++) {
			list.add(T.charAt(i));
		}

		for (int i = list.size() - 1; i >= S.length(); i--) {
			if (list.get(i) == 'A') {
				list.remove(i);
			} else {
				list.remove(i);
				Collections.reverse(list);
			}
		}

		for (char c : list) {
			sb.append(c);
		}

		System.out.println(S.equals(sb.toString()) ? 1 : 0);
	}
}
