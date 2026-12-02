package MixedPracticeProgram;

import java.util.Scanner;

public class ReverseUsing_String_Builder_Buffer {

	public static void main(String[] args)
	{
		// Using String
		System.out.println(" ");
		String str="Honesty is the best policy";
		String rev ="";
		System.out.println("Before Reverse String = " + str.toString());
		for(int i=str.length()-1; i>=0; i--)  {
			rev=rev+str.charAt(i);
		}
		System.out.println("After Reverse using String : = " + rev);
		System.out.println(" ");


		// using StringBuider
		StringBuilder str1=  new StringBuilder("Ranjan Kumar Prasad");
		System.out.println("Before Rever String = " + str1.toString());
		StringBuilder reversStr = str1.reverse();
		System.out.println("After Reverse using StringBuilder = "+ reversStr.toString());
		System.out.println(" ");


		// Using StringBuffer
		StringBuffer str2 = new StringBuffer("Suraj Kumar Yadav");
		System.out.println("Before Reverse String = " + str2.toString());
		StringBuffer reversStr1 = str2.reverse();
		System.out.println("After Revers String Using StringBuffer := "+ reversStr1.toString());
		System.out.println(" ");

	    // Reverse using Console print
	
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number/ Character = ");
		String str3 = sc.nextLine();

		//int num = sc.nextInt();
		//StringBuffer sb =  new StringBuffer(String.valueOf(num));
		//StringBuffer rev = sb.reverse();
		//System.out.println("Reverse Number :"+ rev);

		StringBuilder sb1= new StringBuilder(String.valueOf(str3));
		StringBuilder rev1 = sb1.reverse();
		System.out.println("Reverse Number : "+ rev1);
	}
}
