package JavaStringProgram;

import java.util.Scanner;

public class ReverseUsingString_Builder_Buffer {

	public static void main(String[] args)
	{
		// using StringBuider
		StringBuilder str=  new StringBuilder("Ranjan Kumar Prasad");
		System.out.println("String = " + str.toString());
		StringBuilder reversStr = str.reverse();
		System.out.println("Reverse using String = "+ reversStr.toString());
		System.out.println(" ");

		// Using StringBuffer
		StringBuffer str1 = new StringBuffer("Suraj Kumar Yadav");
		System.out.println("String = " + str1.toString());
		StringBuffer reversStr1 = str1.reverse();
		System.out.println("Revers String Buffer := "+ reversStr1.toString());
		System.out.println(" ");

		// Using String 
		String str2="Honesty is the best policy";
		String rev ="";
		System.out.println("String = " + str2.toString());

		System.out.println("String Length = " + str2.length());

		for(int i=str2.length()-1; i>=0; i--)
		{
			rev=rev+str2.charAt(i);
		}
		System.out.println("String Reverse = "+rev);
	

		// Reverse using Console print
	
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number/ Character = ");

		//int num = sc.nextInt();
		String str3 = sc.nextLine();

		//StringBuffer sb =  new StringBuffer(String.valueOf(num));
		//StringBuffer rev = sb.reverse();
		//System.out.println("Reverse Number :"+ rev);

		StringBuilder sb1= new StringBuilder(String.valueOf(str3));
		StringBuilder rev1 = sb1.reverse();
		System.out.println("Reverse Number : "+ rev1);
	}
}
