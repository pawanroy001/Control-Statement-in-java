package Loops_Statements;

import java.util.Scanner;

public class Password_check {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		String password = "";
		int attempt = 1;
		
		while(!password.equals("admin123")) {
			
			System.out.println("Enter Password");
			password = sc.nextLine();
			System.out.println("Attempts Left: "+ (3-attempt));
			attempt++;
			if(attempt == 3) {
				System.out.println("Account Locked!. Try After Sometime...");
			}
		}
		System.out.println("Access Granted");
		sc.close();
	}

}
