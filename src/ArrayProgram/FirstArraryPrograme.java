package ArrayProgram;

public class FirstArraryPrograme {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/*
		 * int[] a; // Decleration a= new int[3]; // Creation
		 * 
		 * a[0] = 10; // Initialization a[1] = 20; // Initialization a[2] = 30; //
		 * Initialization
		 * 
		 * System.out.println(a[1]);
		 */ // Retrive data meand get data and displayed 
		
		
		// for loop
		int[] a=  {10,20,30,40,50};
		
		for(int i=0; i<a.length; i++)
		{
			System.out.println(a[i]);
		}
		
		// each loop
		for(int i:a)
		{
			System.out.println(i);
		}
			
	}

}
