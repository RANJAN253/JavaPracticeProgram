package JavaBasicProgram;

public class FinallyExample {

	public static void main(String[] args) {

		try
		{
			int a=100,b=0,c;
			c=a/b;
			System.out.println(c);
		}
		//catch(ArithmeticException e)
		//{
			//e.printStackTrace(); // exception, description, stack trace
			//System.out.println(e); // exception, 
			//System.out.println(e.toString());// exception and description
			//System.out.println(e.getMessage()); //Description
		//}
		finally
		{
			System.out.println("I am Finally block");
		}
	}
}