package ArrayProgram;

public class DoubleArraysExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[][] arr= {{10,20,30,},{50,60},{70,80,90,100}};
		System.out.println(arr); //[[I@2c7b84de
		System.out.println(arr[0][0]);//10
		System.out.println(arr.length); //3
		System.out.println(arr[0].length); //3
	//	System.out.println(arr[0][0].length);// error
		
		for(int i=0; i<arr.length; i++)
		{
			for(int j=0; j<arr[i].length; j++)
			{
				System.out.print(arr[i][j]+" ");
			}
			System.out.println(" ");
		}

	}

}
