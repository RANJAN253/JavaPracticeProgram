package JavaStringProgram;

import java.util.Scanner;
public class ConsonantVowlDigit {
	
	public static void main(String[] args)	{
		//String line =  "The website is aw3som3.";
		
		System.out.println("Enter the sentence :");
		Scanner sc = new Scanner(System.in);
		
		String sentence = sc.nextLine();
		
		System.out.println("Total sentence count " + sentence.length());
				
		int vowel = 0, consonants = 0, digit = 0, space = 0, spacialchar=0;
		//line = line.toLowerCase();
		
		for(int i=0; i<sentence.length(); i++)	{
			char ch = sentence.charAt(i);
			
			// check if character is any of a,e,i,o,u
			if(ch == 'a' || ch =='e' || ch == 'i' || ch =='o' || ch == 'u')	{
				++vowel;
			}
			
			// if check character is in between  a to z
			else if((ch >='a') && ch<='z') {
				++consonants;
			}
			//if check character is in between 0 to 9
			else if(ch>='0' && ch <= '9') {
				++digit;
			}
			// if check character is a white space
			else if(ch == ' ') {
				++space;
			}
			
			else if (ch == '@' || ch == '?')
			++ spacialchar;	
		}
		
		System.out.println("Vowels : " + vowel);
		System.out.println("Consonant :" + consonants);
		System.out.println("Digit : " + digit);
		System.out.println("Space :" + space);
		System.out.println("Spacial Character :" + spacialchar);
	}
}