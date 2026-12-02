package JavaStringProgram;
import java.util.Scanner;
public class PalimdromString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("Enter any number and Char : ");
		
		Scanner sc = new Scanner(System.in);
		String s = sc.nextLine();
		
		//String s="madam";
		String rev ="";
		System.out.println("Total Length of String =" +s.length());
		
		for(int i=s.length()-1; i>=0; i--)
		{
			rev=rev+s.charAt(i);
		}
		if(s.equals(rev)) {
			System.out.println("It is Palimdrom");
		}
		else
		{
			System.out.println("It is not Palimdrom");
		}
		
		System.out.println(rev);
	}
}
