package JavaPrintPatternProgram;

import java.util.Scanner;

public class RightTriangleStarPattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Right Triangle Star Pattern
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter any Number: ");
		int num = sc.nextInt();
		
		//int num = 6;
		// outer loop for rows
		for(int i=0; i<num; i++){
			
			//inner loop for colomns
			for(int j=0; j<=i; j++) {
				
				// print star
				System.out.print("*");
			}
			System.out.println(" ");
		}

	}

}
