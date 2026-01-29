package code;

public class LengthOfLastWord {
	public int lengthOfLastWord(String s) {
		int count = 0;
		s = s.trim(); // remove extra spaces

		for (int i = s.length() - 1; i >= 0; i--) {
			if (s.charAt(i) == ' ') {
				break;
			}
			count++;
		}
		return count;
	}

	// Main method
	public static void main(String[] args) {
		LengthOfLastWord sol = new LengthOfLastWord();

		String s = "Hello World   ";
		int result = sol.lengthOfLastWord(s);

		System.out.println("Length of last word: " + result);
	}
}
