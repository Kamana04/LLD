package test;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class FindDuplicate {
    public static void main(String[] args) {
        List<Integer> list = List.of(1,2,3,2,4,1);
        Set<Integer> set = new HashSet<>();

        List<Integer> result =list.stream().filter(i -> !set.add(i)).collect(Collectors.toUnmodifiableList());
        System.out.println(result);
    }
}
