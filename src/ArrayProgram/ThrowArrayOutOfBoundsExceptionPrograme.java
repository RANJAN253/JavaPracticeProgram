package ArrayProgram;

public class ThrowArrayOutOfBoundsExceptionPrograme {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] a = {10,20,30,40,50,60};
		
		//System.out.println(a[7]); // ArrayIndexOutOfBoundsException
		
		for(int arr :a)
		{
			System.out.println(arr);
		}

	}

}
