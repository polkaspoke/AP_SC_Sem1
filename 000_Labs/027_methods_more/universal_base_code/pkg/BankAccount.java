/*
 *	Author:  
 *  Date: 
*/

package pkg;
import java.util.*;

public class BankAccount {
	// -------GLOBAL VARIABLES-------
	String name;
	double ballance;
	int nextAccNum;
	boolean isActive;
	static int accNum = (int)(Math.random()* 950 + 50);


	// -------CONSTRUCTORS-------
	public BankAccount(){
		name = ("unknown");
		nextAccNum = accNum;
		accNum ++;
		ballance = 0;
		isActive = true;
		System.out.println("\n--- Account Info ---");
		System.out.println("Owner: " + name);
		System.out.println("Account Number: " + accNum);
		System.out.println("Balance: " + ballance);
		System.out.println("Status: " + isActive);
	}
	public BankAccount(String n){
		name = n;
		nextAccNum = accNum;
		ballance = 0;
		isActive = true;
		System.out.println("\n--- Account Info ---");
		System.out.println("Owner: " + name);
		System.out.println("Account Number: " + accNum);
		System.out.println("Balance: " + ballance);
		System.out.println("Status: " + isActive);
	}
	public BankAccount(String n, double b){
		name = n;
		nextAccNum = accNum;
		ballance = b;
		isActive = true;
		System.out.println("\n--- Account Info ---");
		System.out.println("Owner: " + name);
		System.out.println("Account Number: " + accNum);
		System.out.println("Balance: " + ballance);
		System.out.println("Status: " + isActive);
	}
	

	// -------METHODS-------

}