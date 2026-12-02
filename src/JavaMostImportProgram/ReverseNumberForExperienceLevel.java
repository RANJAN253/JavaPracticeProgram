package JavaMostImportProgram;

import java.util.Scanner;

public class ReverseNumberForExperienceLevel {
	public static  int reverseNumber(int number)
	{
		int reversed =0;
		while(number != 0)
		{
			int digit = number % 10;
			reversed = Math.addExact(reversed * 10 , digit); // safer (throws exception if overflow)
			number  = number /10;
		}
		return reversed;
	}
	
	public static void main(String[] args)
	{
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("Enter an integer : ");
		
		if(scanner.hasNextInt()) {
			int num = scanner.nextInt();
			try {
				int reversed = reverseNumber(num);
				System.out.println("Reversed number : " + reversed);
			}catch (ArithmeticException e) {
				System.out.println("Error : Integer overflow while reversing the number.");
			}
			
		} else {
			System.out.println("Invalid input : Please enter an integer.");
		}
		
		scanner.close();
	}

}
