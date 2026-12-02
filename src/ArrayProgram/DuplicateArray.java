package ArrayProgram;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
public class DuplicateArray {
	
	//using nexted loop(Basic Approach)
	public void findDuplicate()	{
		int[] arr = {10,20,30,40,50,20,30,60,70};
		System.out.println("Duplicate value are: ");
		
		for(int i=0; i<arr.length; i++)	{
			for(int j=i+1; j<arr.length; j++)	{
				if(arr[i] == arr[j] ) {
					System.out.println(arr[i]);
					break;
				}
			}
		}
	}
	
	//Using HashSet(Most Preferred in Interviews)
	public void findDuplicateWithHashSet() {
		int[] arr = {10,20,30,40,50,20,30,60,70};
		HashSet<Integer> set = new HashSet<>();
		System.out.println("Set Hash Duplicate value are: ");
		
		for(int num:arr) {
			if(!set.add(num)) {
				System.out.println(num);
			}
		}
	}
	
	// using HashMap (Frequency Count)
	public void findDuplicateWithHashMap() {
		int[] arr = {10, 20, 30, 40, 20, 50, 30, 60};
	    HashMap<Integer, Integer> map = new HashMap<>();
	    for (int num : arr) {
	    	map.put(num, map.getOrDefault(num, 0) + 1);
	    }
	    
	    System.out.println("Duplicate values by HashMap are:");
	    for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
	    	if (entry.getValue() > 1) {
	    		System.out.println(entry.getKey());
	    	}
	    }
	}
	
	//Main Class
	public static void main(String[] args)	{
		DuplicateArray obj = new DuplicateArray();
		obj.findDuplicate();
		obj.findDuplicateWithHashSet();
		obj.findDuplicateWithHashMap();
	}
}
