package test;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/*Partition numbers (even/odd)
Input: [1,2,3,4,5]
Output: {true=[2,4], false=[1,3,5]}*/
public class PartitionNumbers {
    public static void main(String[] args) {
        List<Integer> list = List.of(1,2,3,4,5);
        Map<Boolean, List<Integer>> listMap = list.stream().collect(Collectors.partitioningBy(n -> n % 2 == 0));
        System.out.println(listMap);
    }
}

