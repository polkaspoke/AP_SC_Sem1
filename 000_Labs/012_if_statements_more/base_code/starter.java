/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("What is your first number?");
		int num1 = sc.nextInt();
		
		System.out.println("What is your second number?");
		int num2 = sc.nextInt();
		
		if (num1 == num2){
			System.out.println("The numbers are equal");
		}
		else{
			System.out.println("The numbers are not equal");
			
		}
		
		
		
	}
}
