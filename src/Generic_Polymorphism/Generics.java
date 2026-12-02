package Generic_Polymorphism;

public class Generics {
	/*// overloading
	public void printArray(String []s){
		for(int i=0; i<s.length; i++)
		{
			System.out.println(s[i]);
		}
	}
	// overloading
	public  void printArray(Integer []n) {
		for(int i=0; i<n.length; i++)
		{
			System.out.println(n[i]);
		}
	}
	*/
	
	// Generic method
	public <T> void printArray(T []n) {
		for(int i=0; i<n.length; i++)
		{
			System.out.println(n[i]);
		}
	}
	public static void main(String []args) 	{
		Generics g = new Generics();
		
		String[] countries = {"Indai", "Pakistan", "Bhutan", "USA","Singapore"};
		g.printArray(countries);
		
		Integer[] num = {10,20,30,40,50,60};
		g.printArray(num);
	}

}
