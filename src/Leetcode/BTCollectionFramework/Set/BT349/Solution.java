package Leetcode.BTCollectionFramework.Set.BT349;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

//nums1 = [4,7,9,7,6,7] -> Set1 = 4,7,9,6
//nums2 = [5,0,0,6,1,6,2,2,4] -> Set2 = 5,0,6,1,2,4
//Expected: [6,4]
class Solution {

// CÁCH 1: Dùng nhiều Set -> 4ms
//    public static int[] intersection(int[] nums1, int[] nums2) {
//        Set<Integer> set1 =  new HashSet<Integer>();
//        for (int i : nums1){
//            set1.add(i);
//        }
////      Set 1 =   4,7,9,6 --> remove duplicate
//        Set<Integer> set2 =  new HashSet<Integer>();
//        for (int i : nums1){
//          set2.add(i);
//        }
////      Set 2 = 5,0,6,1,2,4 --> remove duplicate
//        Set<Integer> set3 =  new HashSet<Integer>();
//        Set<Integer> set4 =  new HashSet<Integer>();
//        for (int i: set1) {
//            set3.add(i);
//        }
//        for (int i: set2) {
//            if (!set3.add(i)){
//                set4.add(i);
//            }
//        }
//        int[] result =  new int[set4.size()];
//        int index=0;
//        for (int i: set4) {
//            result[index++] = i;
//        }
//        return result;
//    }

// CÁCH 2: Dùng ít Set, tối ưu hơn -> 2ms
    public static int[] intersection(int[] nums1, int[] nums2) {
        Set<Integer> set1 =  new HashSet<Integer>();
        for (int i : nums1){
            set1.add(i);
        }
//      Set 1 =   4,7,9,6 --> remove duplicate
        Set<Integer> set2 =  new HashSet<Integer>();
        for(int i : nums2){ //[5,0,0,6,1,6,2,2,4]
            if (set1.contains(i)){
                set2.add(i);
            }
        }

        int[] result =  new int[set2.size()];
        int index=0;
        for (int i: set2) {
            result[index++] = i;
        }
        return result;
    }
}
