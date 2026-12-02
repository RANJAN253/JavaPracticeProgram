package JavaStringProgram;
public class FindVoweOnly {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "Hi Welcome to my world!";
		int vowel=0;
		
	    for(int i=0; i<str.length(); i++) {
	    	
	    	char ch = str.charAt(i);
	    	
	    	if(ch == 'a'||ch == 'e'|| ch == 'i' || ch == 'o' ||    ch == 'u')
	    	
	        
	    	 System.out.println("Given string contains " +  ch);
	    }
	   
	}
}
