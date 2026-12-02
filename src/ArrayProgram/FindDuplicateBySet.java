package ArrayProgram;

import java.util.HashSet;
import java.util.Set;

public class FindDuplicateBySet {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {3,5,4,3,2,2,1,3};
		
		System.out.println("Duplicate Element are : ");
		Set<Integer> s = new HashSet<>();
		
		for(int no:arr)
		{
			//boolean b =s.add(no);
			if(s.add(no)==false)
			{
				System.out.println(no +" ");
			}
		}

	}

}
