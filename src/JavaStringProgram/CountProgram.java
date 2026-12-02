package JavaStringProgram;

public class CountProgram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "the quick brown fox jumps right over the lazy dogs";
		int count = 0;
		for(int i=0; i<str.length(); i++){
			if(str.charAt(i)!=' ')
			count++;
			}
			System.out.println("Total number of characters in a string : " +count);
	}
}
