package JavaStringProgram;

public class StringSecondExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String str1 = "Ranjan";
		String str2 = "Ranjan";
		String str3 = new String("Ranjan");
		
		String str4 = null;
		
		System.out.println(str1==str2);  // true
		System.out.println(str1==str3); //false
		
		
		System.out.println(str1.equals(str3));//true
		
		System.out.println("ranjan kumar".equals(str4));// 
		
		System.out.println(str4.equals("ranjan kumar"));  // NullPointerException
		

	}

}
