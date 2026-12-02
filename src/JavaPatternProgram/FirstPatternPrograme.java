package JavaPatternProgram;

public class FirstPatternPrograme {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//int num=4;
		for(int i=1; i<=5; i++)
		{
			//for(int j=1; j<=i; j++)
			for(int j=5; j>=i; j--)
			{
				System.out.print("*");
			}
			System.out.println(" ");
		}
	}
}