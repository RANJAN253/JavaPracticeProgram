package JavaStringProgram;

public class SplitExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String str1 = "Ranjan,Kumar,prasad";
		
		String [] str2 = str1.split(",");
		for(String str3 :str2)
		{
			System.out.print(str3);
			System.out.print(" ");
		}
		
		
		

	}

}
