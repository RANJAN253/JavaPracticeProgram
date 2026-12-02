package JavaBasicProgram;

public class PalindromNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//A Palindrome number is a number that is same after reverse. 121,545, madam,LOL
		
		int rem,rev=0;
		int num =121;	
		int temp=num;
		
		while(num>0) {
			rem=num%10; // getting remainder
			rev=(rev*10)+rem;
			num=num/10;
		}
		if(temp==rev) {
			System.out.println(temp+ " is palindrome number ");
			
		}
		else {
			System.out.println(temp+ " is Not Palindrome");
		}
			
		

	}

}
