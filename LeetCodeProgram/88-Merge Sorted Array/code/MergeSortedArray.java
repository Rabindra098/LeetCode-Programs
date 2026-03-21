package code;

import java.util.Arrays;

public class MergeSortedArray {
    public static void main(String[] args) {

        int nums1[] = {1,2,3,0,0,0};
        int nums2[] = {2, 5, 6};

        int m = 3, n = 2;   // ✅ correct m value

        mergeSort(nums1, m, nums2, n);

        // ✅ print result
        System.out.println(Arrays.toString(nums1));
    }

    public static void mergeSort(int[] nums1, int m, int[] nums2, int n) {

        int i = m;  // start inserting from index m

        // ✅ copy nums2 into nums1
        for (int j = 1; j < n; j++) {
            nums1[i] = nums2[j];
            i++;
        }

        // ✅ sort the array
        Arrays.sort(nums1);
    }
}