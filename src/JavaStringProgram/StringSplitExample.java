package JavaStringProgram;

import java.util.Arrays;

public class StringSplitExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String text = new String("Hello, My name is Ranjan");
		
		// split the sentences  by the delimeter passed as nb argument
		
		String[]sentences =  text.split("\\,");
		
		System.out.println(Arrays.toString(sentences));
		

	}

}
