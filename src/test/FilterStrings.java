package test;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/*13. Filter strings starting with "a"
Input: ["apple", "banana", "avocado"]
Output: ["apple", "avocado"]*/
public class FilterStrings {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("apple", "banana", "avocado");
        List<String> stringList = list.stream().filter(s -> s.startsWith("a")).toList();
        System.out.println(stringList);
    }
}
