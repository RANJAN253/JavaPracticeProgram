package JavaBasicProgram;

import java.util.Scanner;

public class Multiple_Action {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Input first Number:");
		int num1 = sc.nextInt();
		
		System.out.println("Input Second Number:");
		int num2 = sc.nextInt();
		
		System.out.println(num1 + " + " + num2 + " = " + (num1 + num2));
		
		System.out.println(num1 + " - " + num2 + " = " + (num1 - num2));
		
		System.out.println(num1 + " * " + num2 + " = " + (num1 * num2));
		
		System.out.println(num1 + " / " + num2 + " = " + (num1 / num2));
		
		System.out.println(num1 + " mod " + num2 + " = " + (num1 % num2));
		
				

	}

}
