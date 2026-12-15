import java.io.*;

public class Main {
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		String s = br.readLine();
		int sum = 0;
		StringBuilder sb = new StringBuilder();

		boolean negative = false;
		for (int i = 0; i < s.length(); i++) {
			if (s.charAt(i) >= '0' && s.charAt(i) <= '9') {
				sb.append(s.charAt(i));
			} else {
				if (sb.length() != 0) {
					if (negative) {
						sum -= Integer.parseInt(sb.toString());
					} else {
						sum += Integer.parseInt(sb.toString());
					}
					sb.setLength(0);
				}

				if (s.charAt(i) == '-') {
					negative = true;
				}
			}
		}

		if (negative) {
			sum -= Integer.parseInt(sb.toString());
		} else {
			sum += Integer.parseInt(sb.toString());
		}

		System.out.println(sum);
	}
}