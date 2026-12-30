package streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {
//        int[] array = {1,2,3,4,5};
//        int sum = 0;
//
//        for (int i = 0; i < array.length; i++) {
//            if (array[i] % 2 == 0) {
//                sum += array[i];
//            }
//        }
//
//        int[] array2 = {1,2,3,4,5};
//        int sum2 = Arrays.stream(array2).filter(n -> n % 2 == 0).sum();
//        System.out.println("sum: " + sum);
//        System.out.println("sum2: " + sum2);
//
//        List<String> list = Arrays.asList("apple", "banana", "cherry");
//
//        Stream<String> stringStream = list.stream();
//
//        Stream<Integer> integerStream = Stream.of(1,23,4,5,6,7);
//
//        Stream<Integer> limit = Stream.iterate(0, n -> n + 1).limit(100);
//
//        Stream<Integer> randomNumber = Stream.generate(() -> (int) (Math.random() * 10)).limit(10);
//
//        randomNumber.forEach(System.out::print);

        List<Integer> integerList = Arrays.asList(1,3,43,35,3,23,4,6, 0, 1,234,45,6);
        List<Integer> filterList = integerList.stream().filter(x -> x % 2 == 0).distinct().collect(Collectors.toList());
        System.out.println("Filter List: " + filterList);

        List<Integer> addInt = filterList.stream()
                .map(x -> x + 2)
                .sorted((a, b) -> b - a)
                .limit(3)
                .skip(1)
                .collect(Collectors.toList());
        System.out.println("Map List: " + addInt);
    }
}
