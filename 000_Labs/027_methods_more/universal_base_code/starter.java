/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.*;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Welcome to the Poole ATM!\nWe're going to create a bank account! What info do we know?\n1 - Nothing\n2 - Owner\n3 - Owner and Initial Deposit");
		int num = sc.nextInt();
		sc.nextLine();
		
		if (num == 1){
			BankAccount one = new BankAccount();
		}
		else if (num == 2){
			System.out.println("What is the name of the owner of this bank account?");
			String owner = sc.nextLine();
			BankAccount one = new BankAccount(owner);
		}
		else if (num ==3){
			System.out.println("What is the name of the owner of this bank account?");
			String owner = sc.nextLine();
			System.out.println("How much are you initally depositing into this account?");
			int mon = sc.nextInt();
			BankAccount one = new BankAccount(owner,mon);
		}
		else{
			System.out.println("You don't like to listen to instructions :P");
		}
		System.out.println("Would you like to check your balance of this account? (yes/no)");
		String yn = sc.nextLine();
		
		if(yn.equals ("yes")){
			System.out.println("Ballance " + BankAccount(owner,mon));
			System.out.println("Thank you for coming to the Poole ATM!");
		}
		else if(yn.equals ("no")){
			System.out.println("Thank you for coming to the Poole ATM!");
		}
		else{
			System.out.println("You don't like to listen to instructions :P");
		}
		
	}
}
