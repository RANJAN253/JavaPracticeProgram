package JavaMostImportProgram;

public class ReverseNumberwithNoChangeWord {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// String str = "Welcome to Automation Testing";
		 
	       String str = "I love Java Programming";

	        String[] words = str.split(" ");

	        for (int i = words.length - 1; i >= 0; i--) {
	            System.out.print(words[i] + " ");
	        }
	    }

}
