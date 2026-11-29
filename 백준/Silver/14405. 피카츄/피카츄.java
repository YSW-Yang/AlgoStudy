import java.io.*;

public class Main {

	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		String s = br.readLine();
		
		boolean res = true;
		for (int i = 0; i < s.length(); i++) {
			if (s.charAt(i) == 'p') {
				if (i + 1 >= s.length() || s.charAt(i + 1) != 'i') {
					res = false;
					break;
				}
				i++;
			} else if (s.charAt(i) == 'k') {
				if (i + 1 >= s.length() || s.charAt(i + 1) != 'a') {
					res = false;
					break;
				}
				i++;
			} else if (s.charAt(i) == 'c') {
				if (i + 2 >= s.length() || s.charAt(i + 1) != 'h' || s.charAt(i + 2) != 'u') {
					res = false;
					break;
				}
				i += 2;
			} else {
				res = false;
				break;
			}
		}
		
		System.out.println(res ? "YES" : "NO");
	}
}