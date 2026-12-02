package Constructor;

public class DefaultConstructor1 
{
	int id;
	String name;
	
	void display()
	{
		System.out.println(id+""+name);
	}

	public static void main(String[] args) 
	{
		DefaultConstructor1 s1 = new DefaultConstructor1();
		DefaultConstructor1 s2 = new DefaultConstructor1();
		s1.display();
		s1.display();

	}

}
