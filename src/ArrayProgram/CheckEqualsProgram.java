package ArrayProgram;

import java.util.Arrays;

public class CheckEqualsProgram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] arr1 = {2,3,4};
		int[] arr2 = {1,2,3};
		
		//System.out.println(arr1.equals(arr2)); // false
		System.out.println(Arrays.equals(arr1,arr2)); //false (using Arrays.equal()
		
		int[] arr3 = {2,3,4};
		
		System.out.println(Arrays.equals(arr1, arr3)); //true
		

	}

}
