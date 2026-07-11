package test;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/*5. Sort list of strings by length
Input: ["java", "c", "python"]
Output: ["c", "java", "python"]*/
public class SortListByLength {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("java", "c", "python");
         list.sort(Comparator.comparingInt(String::length));
         System.out.println(list);
    }
}
