package AccessModier;

public class EncapTestCase {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//creating instance of Account class
		EncapAccount acc = new EncapAccount();
		
		//setting values through setter methods
		acc.setAcc_No(852547855);
		acc.setName("Ranjan prasad");
		acc.setEmail("ranjankmr25@gmail.com");
		acc.setAmout(500000);
		
		//getting values through getter methods
		System.out.println(acc.getAcc_No()+" "+acc.getName()+" "+acc.getEmail()+" "+acc.getAmount());
		
		
		

	}

}
