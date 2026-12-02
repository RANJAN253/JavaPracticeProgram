package JavaStringProgram;

public class StringBuilderInsert {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		StringBuilder sb = new StringBuilder("Hello");
		sb.insert(1, "java");// now original string is changed
		System.out.println(sb);// Print  Hjavaello

	}

}
