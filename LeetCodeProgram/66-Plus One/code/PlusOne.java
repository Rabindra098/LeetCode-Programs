package code;

public class PlusOne {
	public int[] plusOne(int[] digits) {

		for (int i = digits.length - 1; i >= 0; i--) {
			if (digits[i] + 1 != 10) {
				digits[i] += 1;
				return digits;
			}
			digits[i] = 0;
		}

		int[] newDigits = new int[digits.length + 1];
		newDigits[0] = 1;
		return newDigits;
	}

	// Main method
	public static void main(String[] args) {
		PlusOne sol = new PlusOne();

		int[] digits = { 9, 9, 9 };
		int[] result = sol.plusOne(digits);

		System.out.print("Result: ");
		for (int num : result) {
			System.out.print(num + " ");
		}
	}
}
