package test;

import java.util.List;
import java.util.stream.Collectors;

/*10. Remove duplicates from list
Input: [1,2,2,3]
Output: [1,2,3]*/
public class RemoveDuplicates {
    public static void main(String[] args) {
        List<Integer> list = List.of(1,2,2,3);
        List<Integer> integerList = list.stream().distinct().collect(Collectors.toUnmodifiableList());
        System.out.println(integerList);
    }
}
