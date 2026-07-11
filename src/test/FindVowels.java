package test;

public class FindVowels {
    public static void main(String[] args) {
        String str = "Hello World!";

        str.chars().mapToObj(c ->(char)c)
                .filter(c -> c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u')
                .forEach(System.out::println);

        //reverse string
    }
}
