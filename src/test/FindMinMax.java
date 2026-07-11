package test;

import java.util.List;

/*7. Find max and min element
Input: [10, 20, 5, 30]
Output: max=30, min=5*/
public class FindMinMax {
    public static void main(String[] args) {
        List<Integer> list = List.of(10, 20, 5, 30);
        Integer max = list.stream().max(Integer::compare).get();
        Integer min = list.stream().min(Integer::compare).get();
        System.out.println("max=" + max + ", min=" + min);
    }
}
