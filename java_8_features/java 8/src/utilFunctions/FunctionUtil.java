package utilFunctions;

import java.util.function.Function;

public class FunctionUtil {
    public static void main(String[] args) {

        Function<String, String> function1 = x-> x.substring(0,5);
        Function<String, String> function2 = x -> x.toUpperCase();
        Function<String, String> andThen = function1.andThen(function2);
        System.out.println("And Then: " + andThen.apply("awesome"));

        Function<Integer, Integer> test1 = x -> x + 2 + 1;
        Function<Integer, Integer> test2 =  x -> x * 2;

        System.out.println("Compose 1: " + test1.compose(test2).apply(12)); // 27
        System.out.println("Compose 2: " + test2.compose(test1).apply(12)); // 30

        Function<String, String> identity = Function.identity();
        System.out.println("Identity: " + identity.apply("Test"));
    }
}
