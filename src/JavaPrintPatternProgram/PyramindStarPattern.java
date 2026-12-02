package JavaPrintPatternProgram;

public class PyramindStarPattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int num = 6;
		//outer loop work for rows 
		for(int i=0; i<num; i++)
		{
			//inner loop for space
			for(int j=num-i; j>1; j--)
			{
				//print space between two stars
				System.out.print(" ");
			}
			//inner loop for colomns
			for (int j=0; j<=i; j++)
			{
				System.out.print("*");
			}
			System.out.println();
		}

	}

}
