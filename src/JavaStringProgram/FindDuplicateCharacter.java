package JavaStringProgram;
import java.util.HashMap;
import java.util.Map;

public class FindDuplicateCharacter {
    public static void main(String[] args) {
        String str = "programming";
        Map<Character, Integer> map = new HashMap<>();  //HashMap data ko Key-Value pair mein store karta hai.

        for (char ch : str.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);//getOrDefault
        }
        for (Map.Entry<Character, Integer> entry : map.entrySet()) {  //Duplicate characters print karna

            if (entry.getValue() > 1) {
                System.out.println(entry.getKey() + " = " + entry.getValue());
            }
        }
    }
}
/*
Yahan:
- Character = Key ka data type.
- Integer = Value ka data type.
- HashMap = Data store karne ke liye collection.
map.put('r', 2);
Iska matlab hai String ke har character ko ek-ek karke read karna.
getOrDefault() ka meaning hai:  Agar key already HashMap mein hai, toh uski existing value return karo.
Agar key nahi hai, toh default value 0 return karo.

Yahan toCharArray() String ko character array mein convert karta hai.
entry.getKey() = Character return karega.

entry.getValue() = Character ki counting return karega.
 */