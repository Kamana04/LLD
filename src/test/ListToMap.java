package test;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/*Input: ["apple", "banana"]
Output: {apple=5, banana=6}*/
public class ListToMap {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("apple", "banana");
        list.stream().collect(Collectors.toMap(s -> s, s -> s.length()));
       /* Key = string
        Value = length
        Converts list into map*/
    }
}
