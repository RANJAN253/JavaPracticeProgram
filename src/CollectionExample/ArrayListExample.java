package CollectionExample;

import java.util.ArrayList;
import java.util.List;

public class ArrayListExample {

    public static void main(String[] args) {

        List<String> list = new ArrayList<String>();
        list.add("Java");
        list.add("Selenium");
        list.add("TestNG");
        System.out.println(list.get(1));
    }
}
