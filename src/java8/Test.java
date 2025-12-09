package java8;

import java.util.ArrayList;
import java.util.List;

public class Test {
    public static void main(String[] args) {
        List<String> stringList = new ArrayList<>();
        stringList.add("Hello");
        addToList(stringList, 123);
        String s = stringList.get(1); // What happens here?
        System.out.println(s);
    }

    public static void addToList(List list, Object obj) {
        list.add(obj);
    }
}
