package JavaPrintPatternProgram;

import java.util.Scanner;

public class LeftTriangleStarPattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the any Number: ");
		int num = sc.nextInt();
		
		//int num = 6;
		// out loop work for rows
		for(int i=0; i<num; i++)
		{
			//inner loop work for space
			for(int j=num-i; j>=0; j--)
			{
				//print space between two stars
				System.out.print(" ");
			}
			//inner loop for colomns
			for(int j=0; j<=i; j++)
			{
				//print star
				System.out.print("*");
			}
			//throws the cursor in a new line after printing each line
			System.out.println();
		}

	}

}
