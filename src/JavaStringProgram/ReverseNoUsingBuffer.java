package JavaStringProgram;

import java.util.Scanner;

public class ReverseNoUsingBuffer {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number :");
		
		
		//int num = sc.nextInt();
		String str = sc.nextLine();
		
		
		//StringBuffer sb =  new StringBuffer(String.valueOf(num));
		//StringBuffer rev = sb.reverse();
		
		//System.out.println("Reverse Number :"+ rev);
		
		
		StringBuilder sb1= new StringBuilder(String.valueOf(str));
		StringBuilder rev1 = sb1.reverse();
		System.out.println("Reverse Number : "+ rev1);

	}

}
