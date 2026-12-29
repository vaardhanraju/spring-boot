package utilFunctions;

import java.util.function.Consumer;
import java.util.function.Supplier;

public class ConsumerAndSupplier {
    public static void main(String[] args) {
        Consumer<String> consumer1 = s -> System.out.println(s);
        consumer1.accept("test");

        Consumer<String> consumer2 = s -> System.out.println(s.toUpperCase());
        consumer2.andThen(consumer1).accept("check");

        Supplier<Integer> supplier = () -> 1;
        System.out.println("Supplier: " + supplier.get());
    }
}
