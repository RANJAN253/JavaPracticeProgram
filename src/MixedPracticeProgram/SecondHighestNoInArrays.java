package MixedPracticeProgram;

public class SecondHighestNoInArrays {

    public static void main(String[] args) {

        int[] arr = {10,20,40,60,80,90,100};

        int highest = Integer.MIN_VALUE;
        int secondHighest = Integer.MIN_VALUE;

        for(int num : arr){

            if(num > highest){

                secondHighest = highest;

                highest = num;

            } else if(num > secondHighest && num != highest){

                secondHighest = num;

            }
        }

        if(secondHighest == Integer.MIN_VALUE){

            System.out.println("No Second Highest Value");

        } else {

            System.out.println("Second Highest Value: " + secondHighest);
        }
    }
}
