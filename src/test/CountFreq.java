package test;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/*4. Count frequency of each element
Input: ["a", "b", "a", "c", "b"]
Output: {a=2, b=2, c=1}*/
public class CountFreq {
    public static void main(String[] args) {
        List<String> str = Arrays.asList("a", "b", "a", "c", "b");
        Map<String, Long> result = str.stream().collect(Collectors.groupingBy(s -> s, Collectors.counting()));
        System.out.println(result);
    }
}
