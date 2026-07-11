package test;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/*8. Group elements by length
Input: ["hi", "hello", "hey"]
Output: {2=[hi], 3=[hey], 5=[hello]}*/
public class GroupByLength {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("hi", "hello", "hey");
        Map<Integer, List<String>> listMap = list.stream().collect(Collectors.groupingBy(String::length));
        System.out.println(listMap);
    }
}
