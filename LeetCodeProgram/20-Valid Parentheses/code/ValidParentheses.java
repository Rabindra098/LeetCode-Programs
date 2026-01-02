package code;

import java.util.Stack;

public class ValidParentheses {
	public static void main(String[] args) {
		System.out.println(isValid("()")); // true
		System.out.println(isValid("()[]{}")); // true
		System.out.println(isValid("(]")); // false
		System.out.println(isValid("([])")); // true
		System.out.println(isValid("([)]")); // false
	}

	public static boolean isValid(String s) {

		// Stack to store opening brackets
		Stack<Character> stack = new Stack<>();

		// Traverse each character in the string
		for (char ch : s.toCharArray()) {

			// If opening bracket, push to stack
			if (ch == '(' || ch == '{' || ch == '[') {
				stack.push(ch);
			} else {
				// If closing bracket and stack is empty → invalid
				if (stack.isEmpty()) {
					return false;
				}

				char top = stack.pop();

				// Check for matching pair
				if ((ch == ')' && top != '(') || (ch == '}' && top != '{') || (ch == ']' && top != '[')) {
					return false;
				}
			}
		}

		// If stack is empty → all brackets matched
		return stack.isEmpty();
	}
}
