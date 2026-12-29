import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		HashMap<String, Integer> hashmap = new HashMap<>();
		hashmap.put("black", 0);
		hashmap.put("brown", 1);
		hashmap.put("red", 2);
		hashmap.put("orange", 3);
		hashmap.put("yellow", 4);
		hashmap.put("green", 5);
		hashmap.put("blue", 6);
		hashmap.put("violet", 7);
		hashmap.put("grey", 8);
		hashmap.put("white", 9);
		String[] colors = new String[3];
		for (int i = 0; i < 3; i++) {
			colors[i] = br.readLine();
		}

		long result = hashmap.get(colors[0]) * 10 + hashmap.get(colors[1]);

		for (int i = 0; i < hashmap.get(colors[2]); i++) {
			result *= 10;
		}

		System.out.println(result);
	}
}