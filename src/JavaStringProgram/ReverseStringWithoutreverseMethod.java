package JavaStringProgram;

public class ReverseStringWithoutreverseMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="Ranjan kumar prasad";
		
		String rev ="";

		System.out.println(str.length());
		
		for(int i=str.length()-1; i>=0; i--)
		{
			rev=rev+str.charAt(i);
		}
		System.out.println(rev);
	}
}
