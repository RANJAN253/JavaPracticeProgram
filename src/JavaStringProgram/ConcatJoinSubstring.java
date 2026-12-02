package JavaStringProgram;

public class ConcatJoinSubstring {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s1 = "ranjan";
		String s2 = "Java";
		
		System.out.println(s1+s2);    //ranjanjava
		System.out.println(s1+10);     //ranjan10
		System.out.println(s1+20+10);  //ranjan2010
		System.out.println(20+10+s1);   //30ranjan
	//	System.out.println(s1+10-5);    // Error
		System.out.println(s1.concat(s2));//ranjanjava
		//System.out.println(String.join(','s1,s2);
		
	}

}
