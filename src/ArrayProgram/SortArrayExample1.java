package ArrayProgram;
import java.util.Arrays;

public class SortArrayExample1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//define an array of integer type
		int[] arr = {10,12,85,62,52,45,32,10};
		
		//invoking sort() method of the Array class
		Arrays.sort(arr);

		System.out.println("Elements of array sorted in asending order:");
		System.out.println(Arrays.toString(arr));
	
		//prints array using the for loop
		for(int i=0; i<arr.length; i++) {
			System.out.println(arr[i]);
	      }
	}
}
