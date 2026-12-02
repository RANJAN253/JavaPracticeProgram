package List;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ArrayListExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<String> list = new ArrayList<String>();
		list.add("Apple");
		list.add("mangoes");
		list.add("banana");
		
		for(String fruit:list)
		{
			System.out.println(fruit);
		}
		
		Set<String> veg = new HashSet<String>();
		veg.add("Ginger");
		veg.add("Garlic");
		veg.add("Onion");
		veg.add("Ginger");
		
		for(String vegetable:veg)
		{
			System.out.println(vegetable);
		}

	}

}
