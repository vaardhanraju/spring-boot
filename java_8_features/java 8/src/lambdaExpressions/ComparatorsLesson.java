package lambdaExpressions;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ComparatorsLesson {
    public static void main(String[] args) {

        List<Integer> list = new ArrayList<>();
        list.add(2);
        list.add(1);
        list.add(55);
        list.add(23);
        list.add(12);
        list.add(65);

        Collections.sort(list, (a, b) -> b - a);
        System.out.println(list);
    }
}
