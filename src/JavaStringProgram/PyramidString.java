package JavaStringProgram;
import java.util.Scanner;
public class PyramidString {

	public static void main(String[] args) {
		// TODO Auto-generated method stu
		Scanner sc =  new Scanner(System.in);
		
		System.out.println("Enter the Name:");
		String str =sc.nextLine();
		
		
		for(int i=0; i<str.length(); i++)
		{
			for(int j=0;j<i; j++)
			{
				System.out.print(str.charAt(j));
			}
			System.out.println("");
			
			
		}
	}
}