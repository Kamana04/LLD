package test;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class FindFirstNonRepeatingChars {
    public static void main(String[] args) {
        String str = "aabbcde";
        Character ch = str.chars().mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(c -> c, LinkedHashMap::new, Collectors.counting()))
                .entrySet().stream()
                .filter(e -> e.getValue() == 1)
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse(null);
        System.out.println(ch);
       /* Convert string → characters
        Count frequency using groupingBy
        LinkedHashMap keeps order
        Filter where count = 1
        Get first result*/
    }
}
