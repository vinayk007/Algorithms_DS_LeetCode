package java8;

import java.util.*;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class Streams {
    public static void main(String[] args) {
        List<Integer> arr = Arrays.asList(11, 31, 4, 6, 17, 28, 9, 10, 11, 31, 15, 8, 35, 11, 0);
        System.out.println(" -- Original -- : " + arr);
        Predicate<Integer> predicate = (t) -> t > 5;

        System.out.println("Count odd : " + arr.stream().filter(i -> i % 2 != 0).count());
        // Sum array elements
        System.out.println("Sum - reduce : " + arr.stream().reduce((a, b) -> a + b).get());
        System.out.println("Sum - mapToInt intValue : " + arr.stream().mapToInt(Integer::intValue).sum());

        System.out.println("map times 2: " + arr.stream().map(a -> a * 2).toList());
        System.out.println("map minus 2: " + arr.stream().map(a -> a - 2).toList());

        System.out.println("filter even: " + arr.stream().filter(a -> a % 2 == 0).toList());

        System.out.println("filter sorted: " + arr.stream().filter(a -> a % 2 != 0).sorted().toList());
        System.out.println("reverse sorted: " + arr.stream().sorted(Comparator.reverseOrder()).toList());

        System.out.println("frequency groupingBy: " + arr.stream().collect(
                Collectors.groupingBy(Function.identity(), Collectors.counting())));
        System.out.println("Max frequency groupingBy: " + arr.stream().collect(
                        Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .values().stream().mapToInt(i -> i.intValue()).max().getAsInt());
        System.out.println("With frequency=3, groupingBy: " + arr.stream().collect(
                        Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .containsValue(3L));    // any number coming 3 times
    }

    public static void test2(String[] args) {
        List<Integer> arr = Arrays.asList(11, 31, 4, 6, 17, 28, 9, 10, 11, 31, 15, 8, 35, 11, 0);
        System.out.println(" -- Original -- : " + arr);
        System.out.println(arr.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .values().stream().mapToInt(i -> i.intValue()).max());

        Map<Integer, Long> out = arr.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        Collections.max(out.entrySet(), Map.Entry.comparingByValue()).getKey();
    }
}