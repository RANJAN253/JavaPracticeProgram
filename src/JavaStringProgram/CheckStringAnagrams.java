package JavaStringProgram;
import java.util.Arrays;

public class CheckStringAnagrams {
    public static void main(String[] args) {
        String str1 = "listen";
        String str2 = "silent";

        // Step 1: Convert both strings into lowercase
        str1 = str1.toLowerCase();
        str2 = str2.toLowerCase();

        // Step 2: Convert String into Character Array
        char[] arr1 = str1.toCharArray();
        char[] arr2 = str2.toCharArray();

        // Step 3: Sort both arrays
        Arrays.sort(arr1);
        Arrays.sort(arr2);

        // Step 4: Compare both arrays
        if (Arrays.equals(arr1, arr2)) {
            System.out.println("Anagrames found");
        } else {
            System.out.println("Not Anagrams");
        }
    }
}
