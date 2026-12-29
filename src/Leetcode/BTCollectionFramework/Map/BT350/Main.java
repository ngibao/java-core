package Leetcode.BTCollectionFramework.Set.BT350;


public class Main {
    public static void main(String[] args) {
        int[] nums1 = {9,4,9,8,4};
        int[] nums2 = {4,9,5,9,4};

        int[] result = Solution.intersect(nums1,nums2);
        for (int i: result) {
            System.out.print(i + " ");
        }
    }
}
