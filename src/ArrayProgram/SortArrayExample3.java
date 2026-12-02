package ArrayProgram;

public class SortArrayExample3 {
	
	
	//user defined method to sort ar array in ascending  order
	private static void sortArray(int array[], int n)
	{
		for(int i=1; i<n; i++) {
			int j=i;
			int a  = array[i];
			while((j>0)&&(array[j-1]>a)) // returns true when both condition are true
			{
				array[j]=array[j-1];
				j--;
			}
			array[j] = a;
		}
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//initializing an array
		int[] arr = {45,12,75,36,21,15,-8,25,15,98,-75};
		
		System.out.println("Array elements before sorting:\n");
		
		for(int i=0;i<arr.length; i++) {
			System.out.println(arr[i]);
			
			//invoking user defined  method
			sortArray(arr,arr.length);
			
			System.out.println("Array elements after sorting :\n");
			
			//accessing elements of the shorted array
			for(int j=0; j<arr.length; j++) {
			System.out.println(arr[i]);
			}
		}
	}
}