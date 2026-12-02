package ArrayProgram;

import java.util.Arrays;

public class SortAnArray {
	public static void main(String[] args)
	{
		int[] a = {23,45,12,15,59,85,03,20,10,10};
		
		Arrays.sort(a);
		
		for(int temp : a)
		{
			System.out.print(temp+ " ");
		}
	}

}
