package test;

import java.util.Comparator;
import java.util.List;

/*11. Find second highest number
Input: [10, 20, 30, 40]
Output: 30*/
public class FindSecondHighestNumber {
    public static void main(String[] args) {
          /*  Sort descending
            Skip first (highest)
             Take next element*/
        List<Integer> list = List.of(10, 20, 30, 40);
        Integer number = list.stream().sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst()
                .get();
        System.out.println(number);
    }
}
