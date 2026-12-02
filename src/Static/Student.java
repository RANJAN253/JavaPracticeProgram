package Static;

public class Student
{
	int rollno ;
	String name;
	static String college = "IGNOU";
	
	Student(int r, String n)
	{
		rollno = r;
		name = n;
	}
	
	void display()
	{
		System.out.println(rollno+" "+name+" "+college);
	}
	
	public static void main(String[] args)
	{
		Student s1 = new Student(111,"Ranjan");
		Student s2 = new Student(222,"Rajeev");
		
		s1.display();
		s2.display();
	}
	

}
