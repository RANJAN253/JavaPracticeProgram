package Stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FindEvenNoUsingStream {

    public static void main(String[] args) {

        int[] arr = {10, 15, 20, 25, 30, 35, 40, 50, 60, 75};

        System.out.println("Even Number : ");
//First Method
        Arrays.stream(arr)
                .filter(x -> x % 2 == 0)
                .forEach(System.out::println);

//Second Method
        List<Integer> evenNumbers = Arrays.stream(arr)
                .filter(n -> n % 2 == 0)
                .boxed()
                .collect(Collectors.toList());

        System.out.println(evenNumbers);
    }
}
/*
Arrays.stream(arr)  :-  Converts the integer array into an IntStream.

filters             :- % is the modulus operator.  ,
                       It returns the remainder after division.,
                       If a number is divided by 2 and the remainder is 0, it is an even number.

.forEach(System.out::println);  :  prints each filtered even number.

boxed    :  converts primitive int values into wrapper Integer objects so we can collect them into List<Integer>.

What does n -> n % 2 == 0 mean?   :  It is a Lambda expression that checks whether a number is divisible by 2.

What does filter() do in Java 8?   :  The filter() method selects elements that satisfy a given condition.
 */