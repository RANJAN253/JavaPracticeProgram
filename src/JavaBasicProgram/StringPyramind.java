package JavaBasicProgram;

import java.util.Scanner;

public class StringPyramind {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String s;
		int l;
		
		System.out.println("Enter the String: ");
		s = sc.nextLine();
		l = s.length();
		
		for(int i=0; i<l; i++)
		{
			for(int j=0; j<i; j++)
			{
				System.out.print(s.charAt(j));
			}
			System.out.println(" ");
			      
		}                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         
				
	}
}



