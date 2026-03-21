package Array;

import java.util.Arrays;
import java.util.HashMap;

public class ToSum {
	public static void main(String[] args) {
		int arr[]= {2,4,2,3,46,3,9};
		int target=11;
		int [] result=toSum(arr, target);
		System.out.println(Arrays.toString(result));
	}
	public static int[] toSum(int []arr,int target) {
		HashMap<Integer,Integer> map = new HashMap<>();
		for(int i=0;i < arr.length;i++ ) {
			int comp=target-arr[i];
			if(map.containsKey(comp)) {
				return new int[] {map.get(comp),i};
			}
			map.put(arr[i], i);
		}
		return new int[]{};
	}
}
