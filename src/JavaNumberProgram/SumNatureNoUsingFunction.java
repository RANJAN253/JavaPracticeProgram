package JavaNumberProgram;

public class SumNatureNoUsingFunction {
	//static int naturalNumberSum(int n)
	public int sumNaturalNumber(int n)
	{
		int sum=0;
		for(int i=1; i<=n; i++)	{
			sum = sum+i;
		}
		return sum;
	}
	
	public static void main(String[] args) {
		int n=10;
		SumNatureNoUsingFunction obj = new SumNatureNoUsingFunction();
		int Sum = obj.sumNaturalNumber(n);
		System.out.println("Sum is : " + Sum);
		
		//Calling method and prints  the sum;
		//System.out.println("Sum of the Natural Number is : " + naturalNumberSum(n));
	}
}