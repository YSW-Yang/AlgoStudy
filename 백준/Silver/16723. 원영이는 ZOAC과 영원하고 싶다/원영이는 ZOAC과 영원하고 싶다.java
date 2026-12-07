import java.io.*;

public class Main {
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        long N = Long.parseLong(br.readLine());

        long result = 2 * N;
        N /= 2;

        for (int i = 1; N > 0; i++) {
            result += (1L << i) * N;
            N /= 2;
        }

        System.out.println(result);
	}
}