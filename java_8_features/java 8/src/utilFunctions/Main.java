package utilFunctions;

import java.util.Locale;
import java.util.function.Predicate;

public class Main {

    public static void main(String[] args) {

        Predicate<Integer> predicate = x -> x > 10;

        boolean test = predicate.test(2);
        System.out. println("Test: " + test);

        Predicate<String> startWithV = x -> x.toLowerCase().charAt(0) == 'v';
        Predicate<String> endsWith = x -> x.toLowerCase().charAt(x.length() - 1) == 'n';


        System.out.println("And: " + startWithV.and(endsWith).test("vardhan"));
        System.out.println("OR: " + startWithV.or(endsWith).test("vardha"));
        System.out.println("Negate: " + startWithV.negate().test("vardhan"));
        System.out.println("Is Equal: " + Predicate.isEqual("Jay").test("Jay"));
    }
}
