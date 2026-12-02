package JavaBasicProgram;
import java.util.Scanner;
public class FabonacciNo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n1=0,n2=1,n3;
		
		System.out.println("Enter any No: ");
		int num = sc.nextInt();
		
		System.out.println(n1+" "+n2);// printing 0 and 1)
		
		for(int i=2; i<num; i++)// loop starts from 2 because 0 and 1 are already printed
		{
			n3=n1+n2; //1 
			System.out.println("  "+n3);
			n1 = n2;
			n2 = n3;
		}
	}
}
