package ArrayProgram;

public class SortArrayManually {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//creating an instance of an array
		int[]arr = {14,85,66,41,23,15,18,17,-8,-2,-65};

		//sorting logic
		for(int i=0; i<arr.length;i++) {

			for(int j=i+1; j<arr.length; j++) {

				int temp =0;

				if(arr[i]>arr[j])
				{
					temp =arr[i];
					arr[i]=arr[j];
					arr[j]=temp;
				}
			}
			//prints the stored element of the array
			System.out.print(arr[i]);
			System.out.print(" ");

		}
		System.out.println();
		for (int num : arr) {
			System.out.print(num + " ");
		}

	}

}
