package lambdaExpressions;

public class Main {
    public static void main(String[] args) {
        Employee employee = () -> "Software Engineer";

        System.out.println(employee.getName());

        MyClass myClass = new MyClass();
        Runnable runnable = () -> {
            for (int i = 10; i < 20; i++) {
                System.out.println(i);
            }
        };

        Thread thread = new Thread(runnable);
        thread.run();
    }
}
