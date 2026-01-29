package code;

public class FirstOccurrenceInString {
	public int strStr(String haystack, String needle) {
		if (haystack.length() < needle.length()) {
			return -1;
		}

		for (int i = 0; i <= haystack.length() - needle.length(); i++) {
			if (haystack.substring(i, i + needle.length()).equals(needle)) {
				return i;
			}
		}
		return -1;
	}

	// Main method
	public static void main(String[] args) {
		FirstOccurrenceInString sol = new FirstOccurrenceInString();

		String haystack = "hello";
		String needle = "ll";

		int result = sol.strStr(haystack, needle);

		System.out.println("Index of needle: " + result);
	}
}
