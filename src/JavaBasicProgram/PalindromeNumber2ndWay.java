package JavaBasicProgram;
import java.util.Scanner;

public class PalindromeNumber2ndWay {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String original, rev="";// Objects of string class
		Scanner sc=  new Scanner(System.in);
		
		System.out.println("Enter a String/number to check if it is a palindrome : ");
		original =  sc.nextLine();
		
		int length = original.length();
		
		for (int i = length-1; i>=0; i--) {
			rev = rev + original.charAt(i);
		}
			
			if(original.equals(rev)) {
				System.out.println("Entered string/number is a palindrome.");
			}
			else {
				System.out.println("Entered string/number isn't a palindrome");
			}
	}
}