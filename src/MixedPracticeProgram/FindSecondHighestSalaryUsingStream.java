package MixedPracticeProgram;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class FindSecondHighestSalaryUsingStream {

    public static void main(String[] args) {

        List<Integer> salaries = Arrays.asList(50000, 20000, 30000, 40000, 50000, 60000, 70000);

        Integer secondhighest = salaries.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst()
                .orElse(null);
        System.out.println(secondhighest);
    }
}