package Array;

import java.util.HashSet;

public class ContainsDuplicate {
	public static void main(String[] args) {
		int [] num= {1,2,3,3,4};
		System.out.println(containsDuplicate(num));
	}
	public static boolean containsDuplicate(int [] nums) {
		HashSet<Integer> set = new HashSet<>();
		
		for(int num:nums) {
			if(set.contains(num)) {
				return true;
			}
			set.add(num);
		}
		return false;		
	}
}
