package ArrayProgram;
public class DuplicateElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//initialize array
		System.out.println("Duplicate elements in given array: ");
		int[] arr = {1,2,5,4,3,2,1,8,7,6};
		System.out.println("Duplicate elements in given array: ");
		
		// searching for duplicate element
		for(int i=0; i<arr.length; i++) {
			for(int j=i+1; j<arr.length; j++) {
				if(arr[i]==arr[j])
				{
					System.out.println(arr[j]);
				}
			}
		}
	}
	
}
	

