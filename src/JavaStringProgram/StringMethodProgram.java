package JavaStringProgram;
public class StringMethodProgram {

	public static void main(String[] args) {
		
		String s1 = "this is demo";
		String s2 = "Java Programe";
		String s3 = "Java Programe";
		System.out.println(s1.subSequence(3,12)); //    s is d
		System.out.println(s1.length());         // 12
		System.out.println(s1.isEmpty());        // false
		System.out.println(s1.trim());           // This is demo
		System.out.println(s1.equals(s2));       // false
		System.out.println(s2.equals(s3));       //true
		
		// String Searching  Method()  -  indexOf(), lastIndexOf(), contains()- return boolean form, charAt(), endWith(), startsWith(), 
		String s4 = "The quick brown fox jumps right over the lazy dog.";
		System.out.println(s4.indexOf('j'));  // 
		System.out.println(s4.lastIndexOf('b'));
		System.out.println(s4.contains("jumps"));  // true 
		System.out.println(s4.charAt(20));   // j
	//	System.out.println(s4.endsWith('o'));
	//	System.out.println(s4.startsWith('o'));
		
		//String Conversion :- there are two type of conversion  
		// 1) Case Conversion  -  toLowerCase()   and toUpperCase()
		// 2) Type Conversio   -  valueOf()  and tocharArray()
		
		String a = "10";
		String s5 = String.valueOf(a);
		System.out.println(s5);//
		
		
		
		
		
		
	}

}
