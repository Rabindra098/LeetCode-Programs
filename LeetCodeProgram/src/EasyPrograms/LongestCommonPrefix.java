package EasyPrograms;

import java.util.Arrays;

public class LongestCommonPrefix {
	public static void main(String[] args) {
		String[] words = { "flower", "flow", "flight" };
		String result = longestCommonPrefix(words);
		System.out.println("Longest Common Prefix: " + result);
	}

	public static String longestCommonPrefix(String[] v) {
		if (v == null || v.length == 0) {
			return "";
		}
		// Step 1: Sort the array
		Arrays.sort(v);
		String first = v[0];
		String last = v[v.length - 1];
		StringBuilder ans = new StringBuilder();
		// Step 2: Compare first and last strings
		for (int i = 0; i < Math.min(first.length(), last.length()); i++) {
			if (first.charAt(i) != last.charAt(i)) {
				break;
			}
			ans.append(first.charAt(i));
		}
		return ans.toString();
	}
}
