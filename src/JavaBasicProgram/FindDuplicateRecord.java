package JavaBasicProgram;

public class FindDuplicateRecord {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int [] arr = new int[] {1,2,3,4,2,7,8,8,3};
		//int[] arr = new int[] {1,2,3,4,2,7,8,8,3};
		
		System.out.println("Duplicate elements in given array: ");
     //System.out.println("Duplicate value : ");
		
	//	for(int i=0; i<arr.length; i++)
		for(int i=0; i<arr.length; i++)
		{
			//for(int j=i+1; i<arr.length; j++)
			for(int j=i+1; j<arr.length; j++)
			{
				
			//	if(arr[i]==arr[j])
				if(arr[i]==arr[j])
				{
				System.out.println(arr[j]);
				}
			}
		}

	}

}
