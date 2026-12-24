import java.io.*;

public class Main {
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		int N = Integer.parseInt(br.readLine());
		int F = Integer.parseInt(br.readLine());

		N = (N / 100) * 100;

		int num = (F - N % F) % F;

		System.out.printf("%02d", num);
	}
}