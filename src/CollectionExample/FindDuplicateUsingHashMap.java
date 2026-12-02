package CollectionExample;
import java.util.HashMap;
import java.util.Map;

public class FindDuplicateUsingHashMap {

    public static void main(String[] args) {

        String str = "programming";

        HashMap<Character, Integer> map = new HashMap<>();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (map.containsKey(ch)) {
                map.put(ch, map.get(ch) + 1);
            } else {
                map.put(ch, 1);
            }
        }
        System.out.println("Duplicate character ");

        for (Map.Entry<Character, Integer> entry : map.entrySet()) {

            if (entry.getValue() > 1) {
                System.out.println(entry.getKey() + " = " + entry.getValue());
            }
        }
    }
}

/*Character = Stores the character.
Integer = Stores the character count.

char ch = str.charAt(i); = read each character
if (map.containsKey(ch)) - check where the character exits
map.put(ch, map.get(ch) + 1);  - if exits then count 1

containsKey()  - It checks whether a particular key exists in the HashMap.
 */