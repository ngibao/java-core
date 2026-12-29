package Leetcode.BTCollectionFramework.Set.BT350;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

//Input: nums1 = [1,2,2,1], nums2 = [2,2]
//Output: [2,2]
class Solution {
    public static int[] intersect(int[] nums1, int[] nums2) {
        Set<Integer> set =  new HashSet<>();
        List<Integer> list = new ArrayList<>();

        for (int i: nums1){
            set.add(i);
        }
//      s1 = [1,2,2,1]
        for (int i: nums2){ // [2,2]
            if (!set.add(i)){
                list.add(i);
            }
        }
        int[] result = new int[list.size()];
        int index = 0;
        for (int i: list){
            result[index++] = i;
        }
        return result;
    }
}
