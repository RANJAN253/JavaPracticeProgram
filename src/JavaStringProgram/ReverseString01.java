package JavaStringProgram;

public class ReverseString01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String stringinput = "independent";
		
		// convert String to Character Array
		// by using toCharArray
		
		char[] resultarray =  stringinput.toCharArray();
		
		//iteration
		for(int i = resultarray.length-1; i>=0; i--) {
			System.out.print(resultarray[i]);
		}
	}
}
