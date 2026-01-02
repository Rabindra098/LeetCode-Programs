package EasyPrograms;

public class PalindromeNumber {
	public static void main(String[] args) {
		int number = 122; // change value to test
		boolean result = isPalindrome(number);

		if (result) {
			System.out.println(number + " is a Palindrome number");
		} else {
			System.out.println(number + " is NOT a Palindrome number");
		}
	}

	public static boolean isPalindrome(int x) {
		if (x < 0)
			return false;
		String num = x + "";
		return checkPalindrome(num);
	}

	public static boolean checkPalindrome(String num) {
		int left = 0;
		int right = num.length() - 1;
		while (left < right) {
			if (num.charAt(left) != num.charAt(right))
				return false;
			left++;
			right--;
		}
		return true;
	}
}
