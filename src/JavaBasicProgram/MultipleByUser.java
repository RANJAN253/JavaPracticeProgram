package JavaBasicProgram;

import java.util.Scanner;

public class MultipleByUser {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner console = new Scanner(System.in);
		
		int num ;
		
		System.out.print("Enter any positive integer: ");
		num= console.nextInt();
		
		System.out.println("Multiplication Table of " + num);
		
		for( int i=0; i<=10; i++)
		{
			System.out.println(num+" *"+ i + "="+(num*i));
		}

	}

}
