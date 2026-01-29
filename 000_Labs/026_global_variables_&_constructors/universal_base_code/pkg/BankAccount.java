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
	static int accNum = (int)(Math.random()+1000-50*50);


	// -------CONSTRUCTORS-------
	public BankAccount(){
		name = ("unknown");
		nextAccNum = accNum;
		accNum ++;
		ballance = 0;
		isActive = true;
		
	}
	public BankAccount(String n){
		name = n;
		nextAccNum = accNum;
		ballance = 0;
		isActive = true;
	}
	public BankAccount(String n, double b){
		name = n;
		nextAccNum = accNum;
		ballance = b;
		isActive = true;
	}
	

	// -------METHODS-------

}