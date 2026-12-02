package JavaPracticePrograme;

import java.util.Scanner;

public class StringPyramindProgram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String str1 ="Ranjan kumar";
		
		System.out.println("Enter any Character : ");
		Scanner sc = new Scanner(System.in);
		String str = sc.nextLine();
		
		for(int i=0; i<str.length(); i++)
		{
			for(int j=0; j<=i; j++)
			{
				System.out.print(str.charAt(j));
			}
			System.out.println("");
		}

	}

}
