package JavaStringProgram;

public class StringComarision3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str1 =  "Ranjan";
		String str2 =  "Ranjan";
		
		String str3 =  new String("Ranjan");
		
		System.out.println(str1==str2);// true(because both refer to same instance)
		System.out.println(str1==str3);// false ( because str3 refer to instance created in nonpool)
		

	}

}
