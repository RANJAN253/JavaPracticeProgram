package JavaBasicProgram;

import java.util.Scanner;

public class ATMProgram {
	
	public static void main(String[] args)	{
		// declare and initialize balance, withdraw, and deposit
		int balance = 100000, withdraw, deposit;
		Scanner sc = new Scanner(System.in);
		
		while(true) {
			System.out.println("Automated Teller Machine");
			System.out.println("Choose 1 for withdraw");
			System.out.println("Choose 2 for Deposit");
			System.out.println("Choose 3 for check Balance");
			System.out.println("Choose 4 for Exit ");
			System.out.println("Choose the operation you want to perform : ");
			
			//get choice for user
			int choice = sc.nextInt();
			switch(choice) {
				case 1: System.out.println("Enter money to be  withdraw:");
				withdraw =  sc.nextInt();
				
				//check whether the balance is greater than or equal to the withdraw amount
				
				if(balance >=withdraw){
					balance = balance - withdraw;
					System.out.println("Please collect your money");
				}
				else { 
					System.out.println("Insufficient Balance");
				}
				System.out.println("");
				break;
				
				case 2: System.out.println("Enter Money to deposited:");
				deposit = sc.nextInt();
				balance = balance + deposit;
				System.out.println("Your Money has been Successfully deposited");
				System.out.println("");
				break;
				
				case 3 : System.out.println("Balance :" + balance);
				System.out.println("");
				break;
				
				case 4 : System.exit(0);
			}
		}
	}
}