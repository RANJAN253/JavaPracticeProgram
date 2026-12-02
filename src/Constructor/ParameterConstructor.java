package Constructor;

public class ParameterConstructor
{
	int id;
	String name;
	
	ParameterConstructor(int i, String n)
	{
		this.id=i;
		this.name=n;
	}
	void display()
	{
		System.out.println(id+" "+name);
	}

	public static void main(String[] args)
	{
		
		ParameterConstructor s1 = new ParameterConstructor(111, "Ranjan Kumar");
		ParameterConstructor s2 = new ParameterConstructor(112, "Sandeep Mahato");
		s1.display();
		s2.display();
		
	}

}
