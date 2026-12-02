package JavaStringProgram;
import java.util.Scanner;

public class ProgramToUpperCase {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String str;
		
		System.out.println("Enter any String :");
		str = sc.nextLine();
		//String str="Ranjan kumar";
		//System.out.println(str);
		System.out.println(str.toUpperCase());
		System.out.println(str.toLowerCase());
	}
}