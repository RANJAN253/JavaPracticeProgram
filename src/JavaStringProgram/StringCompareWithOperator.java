package JavaStringProgram;

public class StringCompareWithOperator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s1 = new String("ranjan");
		String s2 = new String("ranjan");
		String s3 = "sandeep";
		String s4 = "sandeep";
		String s5 = "Ranjan";
		
		System.out.println(s1==s2);// false
		System.out.println(s3==s4);// true
		System.out.println(s1.equals(s2));// true
		System.out.println(s1.equals(s5));// false
		System.out.println(s1.equalsIgnoreCase(s5));//true
	}
}