package JavaNumberProgram;

public class ReverserNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num =98765, rev=0, rem;
		
		for(int i=0; i<=num; i++)
		{
			rem= num%10;
			rev= rev*10+rem;
			num = num/10;
		}
		
		System.out.println(rev);

	}

}
