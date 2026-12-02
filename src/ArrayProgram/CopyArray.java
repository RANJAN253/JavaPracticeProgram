package ArrayProgram;

public class CopyArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//initialize array
		int[] arr1 = {1,2,3,4,5};
		
		//creating another  array arr2 with size of arr1
		int[] arr2 = new int[arr1.length];
		
		//copying all elements of one array into another
		for(int i=0; i<arr1.length; i++) {
			arr2[i] = arr1[i]; 
		}
		
		//Display element of array arr1
		System.out.print("Elements of original array: ");
		for (int i=0; i<arr1.length; i++){
			System.out.print(arr1[i]+ " ");
		}
		System.out.println();
		
		//Displaying elements of array arr2
		System.out.print("Elements of new Array: ");
		for( int i=0; i<arr2.length; i++) {
			System.out.print(arr2[i]+ " ");
			
		}
	}
}