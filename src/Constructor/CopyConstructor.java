package Constructor;
public class CopyConstructor 
{
	int id;
	String name;
	//constructor to initialize integer and String 
	CopyConstructor(int i, String n)
	{
		id=1;
		name=n;
	}
	
	//constructor to initialize another object
	CopyConstructor(CopyConstructor s)
	{
		id=s.id;
		name = s.name;
	}
	
	void display()
	{
		System.out.println(id+" "+ name);
	}

	public static void main(String[] args) 
	{
		CopyConstructor s1 = new CopyConstructor(111,"Ranjan Kumar");
		CopyConstructor s2 = new CopyConstructor(s1);
		s1.display();
		s2.display();

	}

}
