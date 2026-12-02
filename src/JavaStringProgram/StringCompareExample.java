package JavaStringProgram;

public class StringCompareExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// there are three type of compare method()  - equals ,  compareTo and "==
		
		String str1 = "Ranjan";
		String str2 = "Ranjan";
		
		String str3 = new String("Ranjan");
		
		String str4 = "Saurav";
		
		System.out.println(str1.equals(str2));//true
		System.out.println(str1.equals(str3)); //true
		System.out.println(str1.equals(str4)); // false

	}

}
