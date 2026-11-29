import java.io.*;

public class Main {
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		String s = br.readLine();
		
		boolean res = true;
		for (int i = 0; i < s.length();) {
			if (s.startsWith("pi", i)) {
				i+=2;
			} else if (s.startsWith("ka",i)) {
				i+=2;
			} else if (s.startsWith("chu",i)) {
				i+=3;
			} else {
				res = false;
				break;
			}
		}
		
		System.out.println(res ? "YES" : "NO");
	}
}