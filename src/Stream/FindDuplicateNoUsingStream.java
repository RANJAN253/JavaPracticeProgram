package Stream;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

public class FindDuplicateNoUsingStream {

    public static void main(String[] args) {

        int[] arr = {10,20,30,40,50,60,20,10,30};

        Set<Integer> set = new HashSet<>();

        Set<Integer> duplicates = Arrays.stream(arr)
                .filter(x -> !set.add(x))
                .boxed()
                .collect(Collectors.toSet());

        System.out.println("Duplicate Number: " + duplicates);
    }
}
/*
Set<Integer> set = new HashSet<>();    :  We create an empty HashSet to store unique numbers.
Arrays.stream(arr)	                   :  Converts array into an IntStream
filter()                               :  Filters elements based on a condition
boxed()	                               :  Converts int values into Integer objects
distinct()	Removes duplicate elements
collect()                              :  Collects stream results
groupingBy()	Groups elements by key
counting()	Counts occurrences

 */