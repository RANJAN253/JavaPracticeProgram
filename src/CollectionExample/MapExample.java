package CollectionExample;

import java.util.HashMap;
import java.util.Map;

public class MapExample {

    public static void main(String[] args) {

        Map<Integer, String> map = new HashMap<>();
        map.put(101, "Ranjan");
        map.put(102, "Sandeep  ");
        map.put(103, "Suraj");

        System.out.println(map.get(101));
        System.out.println(map.get(102));
        System.out.println(map.get(103));

        System.out.println(map);

    }
}
