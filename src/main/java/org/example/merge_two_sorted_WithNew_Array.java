package org.example;

import java.util.Arrays;

public class merge_two_sorted_WithNew_Array {
    public static void main(String[] args) {
        int[] nums1 = {1, 5, 6, 10}; // ✅ No need to manually add extra 0s
        int[] nums2 = {2, 2, 3, 5, 6, 6};
        int m = nums1.length;
        int n = nums2.length;

        LogicNew obj = new LogicNew();
        int[] mergedArray = obj.merging(nums1, nums2, m, n); // ✅ Returns a new merged array

        System.out.println("Merged Array Is: " + Arrays.toString(mergedArray));
    }
}

class LogicNew {
    int[] merging(int[] nums1, int[] nums2, int m, int n) {
        int[] merged = new int[m + n]; // ✅ New array to hold the merged result
        int i = 0, j = 0, k = 0;

        // Merge elements while maintaining order
        while (i < m && j < n) {
            if (nums1[i] <= nums2[j]) {
                merged[k++] = nums1[i++];
            } else {
                merged[k++] = nums2[j++];
            }
        }

        // Add remaining elements from nums1
        while (i < m) {
            merged[k++] = nums1[i++];
        }
git
        // Add remaining elements from nums2
        while (j < n) {
            merged[k++] = nums2[j++];
        }

        return merged; // ✅ Return the new merged array instead of modifying nums1
    }
}
