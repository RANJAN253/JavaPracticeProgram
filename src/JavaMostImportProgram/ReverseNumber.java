package JavaMostImportProgram;
import java.util.Scanner;
public class ReverseNumber {

	public static void main(String[] args) 
	{
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the any number :") ;
		int number = scanner.nextInt();
		
		int reversed = 0;
		
		while (number!=0)
		{
			int digit = number % 10;               //get last digit
			reversed  = reversed * 10 + digit;     // Append digit
			number = number /10;                   // Remove last digit
		}
		
		System.out.println("Reversed number : " + reversed);
		scanner.close();

	}

}
