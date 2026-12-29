package functionalInterface;

@FunctionalInterface
public interface InterfaceFI {
    public void sayHello();

    default void greet() {};
    static void goodBye() {};
}
