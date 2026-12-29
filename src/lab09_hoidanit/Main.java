package lab09_hoidanit;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Member mem1 = new Member(1, "Bảo", 21);
        Member mem2 = new Member(1, "Bảo", 25);
        Member mem3 = new Member(3, "An", 19);
        Member mem4 = new Member(4, "Tâm", 25);
        Member mem5 = new Member(5, "Hoàng", 31);

//      Yêu cầu 1: ArrayList
//        List<Member> members = new ArrayList<>();
//        members.add(mem1);
//        members.add(mem2);
//        members.add(mem3);
//        members.add(mem4);
//        members.add(mem5);
//
//        for (Member m:  members) {
//            System.out.println(m);
//        }

//      Yêu cầu 2: HashSet
//        HashSet lưu theo cơ chế hash table nên sẽ gọi hashCode() trước để băm ra mã
//        dựa theo thuộc tính trong hàm đó để biết được vị trí lưu phần tử trong hash table và tìm kiếm nhanh hơn
//        - Trường hợp Băm ra mã giống nhau: HashSet gọi tiếp equals() để so sánh các thuộc tính trong hàm đó để biết được 2 phần tử có trùng không
//        - Nếu trùng thì không lưu, không trùng thì lưu

//        Set<Integer> memberIDs = new HashSet<>();
//        memberIDs.add(mem1.getId());
//        memberIDs.add(mem2.getId());
//        memberIDs.add(mem3.getId());
//        memberIDs.add(mem4.getId());
//        memberIDs.add(mem5.getId());
//
//        for (int id : memberIDs) {
//            System.out.println("ID: " + id);
//        }
//       Yêu cầu 3: TreeSet
//        TreeSet không lưu theo cơ chế hash table nên không gọi tới equals và hashCode
//        mà sẽ gọi tới compareTo để: kiểm tra phần tử trùng và sắp xếp phần tử:
//          + kiểm tra 2 phần tử có giống nhau không dựa vào thuộc tính trong hàm đó (nếu trả về 0 thì là trùng -> không lưu)
//          + Sắp xếp phần tử dựa vào thuộc tính trong hàm đó (trả về số dương là lớn hơn, âm là bé hơn)

//        Set<Member> rankedMembers = new TreeSet<>();
//        rankedMembers.add(mem1);
//        rankedMembers.add(mem2);
//        rankedMembers.add(mem3);
//        rankedMembers.add(mem4);
//        rankedMembers.add(mem5);
//
//        for (Member m :  rankedMembers) {
//            System.out.println(m);
//        }
//    }

//      Yêu cầu 4: HashMap
//        Map<Integer, Integer> pointMap = new HashMap<>();
//        pointMap.put(mem1.getId(), 10);
//        pointMap.put(mem2.getId(), 30); //mem2 trùng key id với mem1 nên sẽ ghi đè luôn mem1
//        pointMap.put(mem3.getId(), 0);
//        pointMap.put(mem4.getId(), 2);
//        pointMap.put(mem5.getId(), 15);
//
////        Vòng lặp của Map khác với vòng lặp của các collection khác
//        for (Map.Entry<Integer, Integer> entry : pointMap.entrySet()) {
//            if (entry.getKey() == 1){
//                entry.setValue(entry.getValue() + 10);
//            }
//        }
//        for (Map.Entry<Integer, Integer> entry : pointMap.entrySet()) {
//            System.out.println("Điểm thưởng " + "Member " + entry.getKey() + ": " + entry.getValue());
//        }
//       Yêu cầu 5: TreeMap
        Map<Integer, String> idNameMap = new TreeMap<>();
        idNameMap.put(mem1.getId(), mem1.getName());
        idNameMap.put(mem2.getId(), mem2.getName());
        idNameMap.put(mem3.getId(), mem3.getName());
        idNameMap.put(mem4.getId(), mem4.getName());
        idNameMap.put(mem5.getId(), mem5.getName());

        for (Map.Entry<Integer, String> entry: idNameMap.entrySet()) {
            System.out.println("Member " + entry.getKey() + " - " + "Name: " + entry.getValue());
        }
    }
}
