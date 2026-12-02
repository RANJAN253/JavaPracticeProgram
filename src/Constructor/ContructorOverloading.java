package Constructor;

public class ContructorOverloading 
{
	int id ;
	String name;
	int age;
	// Creating two argument Constructor
	ContructorOverloading(int i, String n)
	{
		id = i;
		name = n;
	}
	// creatin three argument constructor
	ContructorOverloading(int i, String n, int a)
	{
		id =i;
		name = n;
		age = a;
	}
	
	void display()
	{
		System.out.println(id+" "+name+" "+ age);
	}

	public static void main(String[] args) 
	{
			
		ContructorOverloading s1 = new ContructorOverloading(111, "Ranjan kumar");
		ContructorOverloading s2 = new ContructorOverloading(112, "Sandeep mahato", 35);
		
		s1.display();
		s2.display();

	}

}
