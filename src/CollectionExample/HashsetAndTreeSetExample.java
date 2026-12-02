package CollectionExample;
import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class HashsetAndTreeSetExample {

    public static void main(String[] args) {

       // Set<Integer> set = new HashSet<Integer>();
        Set<Integer> set = new HashSet<>(); //( isko dimond operator kehte hai)

        set.add(30);
        set.add(10);
        set.add(20);
        set.add(10);
        System.out.println(set);

        Set<Integer> set1 = new TreeSet<>();

        set1.add(30);
        set1.add(10);
        set1.add(20);

        System.out.println(set1);

    }

}
