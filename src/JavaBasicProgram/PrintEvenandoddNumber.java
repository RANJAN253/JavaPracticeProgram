package JavaBasicProgram;

import java.util.Scanner;

public class PrintEvenandoddNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		int num;
		
		System.out.println("Enter the Number: ");
		num =sc.nextInt();
		
		for(int i=1; i<=num; i++)
		
		if(i % 2!=0)
		{
			System.out.println(i);
		}
	}
	
}