package Loops_Statements;

public class Login_attempts {
	public static void main(String[] args) {
		int attempt = 1;
		
		
		
		while(attempt<=3) {
			System.out.println("Attempt "+ attempt +": Trying to Login...");
			attempt++;
			
		}
		System.out.println("Account Locked!.");
	}

}
