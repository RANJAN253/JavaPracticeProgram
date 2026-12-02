package JavaBasicProgram;

import java.util.Scanner;

public class StarPattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int val;
		String len;
		System.out.println("Enter the value :");
		val=sc.nextInt();
		
		for(int i=1; i<=val; i++)
		{
			for(int j=1; j<=i; j++)
			{
				System.out.print("*");
			}
			System.out.println("");
		}
	}
}