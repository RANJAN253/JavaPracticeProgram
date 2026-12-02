package MixedPracticeProgram;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class FindDuplicateNumberInArray {

    public static void main(String[] args) {

        int[] arr = {1,2,3,4,5,3,7,9,2};

        Set<Integer> set = new HashSet<>();  //HashSet duplicate values ko store nahi karta.

        Set<Integer> duplicates = new HashSet<>();

        for (int num : arr) {

            if (!set.add(num)) {

                duplicates.add(num);
            }
        }

        // Original Array
        System.out.println(" ");
        System.out.println("Original Array: " + Arrays.toString(arr));

        // Unique Numbers
        System.out.println("Show Store Number:" +set);

        // Duplicate Numbers
        System.out.println("Find Duplicate Number : " + duplicates);

    }
}
