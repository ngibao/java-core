package Leetcode.BTCollectionFramework.Set.BT349;

public class Main {
    public static void main(String[] args) {
        int[] nums1 = {4,9,5};
        int[] nums2 = {9,4,9,8,4};

        int[] result = Solution.intersection(nums1,nums2);
        for (int i: result) {
            System.out.print(i + " ");
        }
    }
}
