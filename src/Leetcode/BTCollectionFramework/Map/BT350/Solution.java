package Leetcode.BTCollectionFramework.Map.BT350;

import java.util.*;

//Input: nums1 = [1,2,2,1], nums2 = [2,2]
//Output: [2,2]

//Input: nums1 = [4,9,5], nums2 = [9,4,9,8,4]
//Output: [4,9]
class Solution {
    public static int[] intersect(int[] nums1, int[] nums2) {
        Map<Integer, Integer> mapNums1 =  new HashMap<>();
        List<Integer> list =  new ArrayList<>();
//      Duyệt vòng lặp nums1:
//          - Nếu trong map đã có key bằng với phần tử đó thì giữ nguyên key, sau đó value +1
//          - Nếu map chưa có key bằng phần tử đó thì thêm vào map và set value = 1
        for (int i=0; i<nums1.length; i++){
//            if (mapNums1.containsKey(nums1[i])){
//                mapNums1.put(nums1[i], mapNums1.get(nums1[i]) + 1);
//            }
//            else {
//                mapNums1.put(nums1[i], 1);
//            }
//          Dùng getOrDefault(key, defaultValue):
//              + Trả về value của key nếu key có tồn tại
//              + Trả về defaultValue nếu key không tồn tại
            mapNums1.put(nums1[i], mapNums1.getOrDefault(nums1[i],0)+1);
        }

//      Duyệt nums2 để xem:
//          - Nếu phần tử nums2[i] bằng với key của mapNums1 thì lấy value của key đó -1
//          - Sau đó kiểm tra nếu value còn >= 0 thì thêm key đó (phần tử nums2[i] hiện tại)
//          vào List kết quả luôn
        for (int i=0; i<nums2.length; i++){     // mapNums1 = {4,1; 9,1; 5,1}
            if (mapNums1.containsKey(nums2[i])){ //Input: nums1 = [4,9,5], nums2 = [9,4,9,8,4]
                mapNums1.put(nums2[i], mapNums1.get(nums2[i]) - 1);
                if (mapNums1.get(nums2[i]) >= 0){
                    list.add(nums2[i]);
                }
            }
        }
//      Do đề yêu cầu trả về mảng int[] nên tạo mảng int[] copy từ List đã chứa các phần tử kết quả
        int[] result = new int[list.size()];
        for (int i=0; i<list.size(); i++){
            result[i] = list.get(i);
        }
        return result;
    }
}
