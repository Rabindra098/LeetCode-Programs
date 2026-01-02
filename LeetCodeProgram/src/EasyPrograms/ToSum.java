package EasyPrograms;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class ToSum {
	public static void main(String[] args) {
		int num[] = { 3, 4, 2, 4, 5 };
		int target = 5;
		int[] result = toSum(num, target);
		System.out.println("Indexes: " + Arrays.toString(result));
		System.out.println("Values: " + num[result[0]] + ", " + num[result[1]]);
	}

	public static int[] toSum(int[] num, int target) {
		Map<Integer, Integer> map = new HashMap<>();
		for (int i = 0; i < num.length; i++) {
			int comp = target - num[i];
			if (map.containsKey(comp)) {
				return new int[] { map.get(comp), i };
			} else {
				map.put(num[i], i);
			}
		}
		throw new IllegalArgumentException("No Match");
	}

}
