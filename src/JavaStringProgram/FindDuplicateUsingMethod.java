package JavaStringProgram;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class FindDuplicateUsingMethod
{
	public static void main(String a[])  	{
		FindDuplicateUsingMethod dcf = new FindDuplicateUsingMethod();
		dcf.findIt("India is my country");
	}
	public void findIt(String str)
	{  
		Map<Character, Integer> baseMap = new HashMap<Character, Integer>();  
		char[] charArray = str.toCharArray();  
		for (Character ch : charArray)   {
			 if (baseMap.containsKey(ch))  {
				 baseMap.put(ch, baseMap.get(ch) + 1); 
			 }
			 else {
				 baseMap.put(ch, 1);  
			 }
			 
		     Set<Character> keys = baseMap.keySet();  
		     
		     for(Character ch1 : keys)  {
		    	 if (baseMap.get(ch) > 1)  	 {
		    		 System.out.println(ch + "  is " + baseMap.get(ch) + " times");  
		    	 }
		     }
		 }
	}

}
