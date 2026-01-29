/*
 *	Author: DR. SCHPOK
 *  Date: IDK LOOK IT UP
 *	Collaborator(s): 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter 2 numbers to create a range for your random number"); 
		System.out.println("What is your first number? (integer)"); 
		int num1 = sc.nextInt();
		System.out.println("What is your second number? (integer)"); 
		int num2 = sc.nextInt();
		
		while (num1 >= num2){
			System.out.println("Invalid second number, please input a number greater than your first number"); 
			System.out.println("What is your second number? (integer)"); 
			num2 = sc.nextInt();
		} 
		
		System.out.println("____________________________________________"); 
		
		num1 = num1 - num2;
		
		int count = 1;
		
		while (count <= 5){
			System.out.print((int)(Math.random()*num1 + num2) + ", ");
			count = count + 1;
		}
		
		
	}
}
