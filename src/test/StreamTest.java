package test;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamTest {

    public static void main(String[] args) {
        List<String> list = Arrays.asList("jaaava", "neet");
       /* Combine all strings
        Remove duplicate characters
        Keep only unique characters*/
        List<String> result = list.stream().flatMap(m -> m.chars().mapToObj(c -> String.valueOf((char) c)))
                .distinct().collect(Collectors.toList());
        System.out.println(result);
        //output:

//["j","a","v","n","e","t"]

    }
}
