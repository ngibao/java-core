package Leetcode.BTCollectionFramework.Map.BT350;


public class Main {
    public static void main(String[] args) {
        int[] nums1 = {1,2,2,1};
        int[] nums2 = {2,2};

        int[] result = Solution.intersect(nums1,nums2);
        for (int i: result) {
            System.out.print(i + " ");
        }
    }
}
