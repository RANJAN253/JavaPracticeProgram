package JavaStringProgram;
import java.util.Scanner;
public class FindVowel {
	public static void main(String[] args)
	{
		System.out.println("Enter the sentence :  ");
		
		Scanner sc =  new Scanner(System.in);
		String str = sc.nextLine();
		
		System.out.println("Total sentence count " + str.length());
		
		int vowel =0;
		
		for(int i=0; i<str.length(); i++)	{
			char ch = str.charAt(i);
			
			// check if character is any of a,e,i,o,u
			if(ch == 'a' || ch =='e' || ch == 'i' || ch =='o' || ch == 'u')	{
				vowel++;
			}
		}
		System.out.println("Vowels = " + vowel);
	}
}