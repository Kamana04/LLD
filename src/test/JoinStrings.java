package test;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/*12. Join strings
Input: ["java", "is", "fun"]
Output: "java is fun"*/
public class JoinStrings {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("java", "is", "fun");
        String collected = list.stream().collect(Collectors.joining(" "));
        System.out.println(collected);
    }
}
