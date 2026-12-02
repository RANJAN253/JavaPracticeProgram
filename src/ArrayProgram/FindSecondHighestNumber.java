package ArrayProgram;

public class FindSecondHighestNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] arr = {10, 52, 4, 8, 6, 5, 7, 9, 15, 90};
		int temp;

		for (int i = 0; i < arr.length; i++) {

			for (int j = i + 1; j < arr.length; j++) {

				//if(arr[i]>arr[j])//2nd smallest number

				if (arr[i] < arr[j]) { // 2nd largest number
					temp = arr[i];
					arr[i] = arr[j];
					arr[j] = temp;
				}
			}
			if (i == 1) {
				break;
			}
		}
		for (int i = 0; i < arr.length; i++) {
			System.out.println(arr[i] + " ");
		}
		System.out.println("Second Highest Number :" + arr[1]);
	}
}