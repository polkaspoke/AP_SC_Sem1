/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("What is your first integer?"); 
		int num1 = sc.nextInt();
		System.out.println("What is your second integer?"); 
		int num2 = sc.nextInt();
		System.out.println("What is your third integer?"); 
		int num3 = sc.nextInt();
		
		System.out.println("______________________________________________________________________________");
		
		//BIGGGGG
		if (num1 > num2 && num1 > num3){
			System.out.println( num1 + " is the biggest number\nWhich was your first number");
		}
		else if (num2 > num3 && num2 > num1){
			System.out.println( num2 + " is the biggest number\nWhich was your first number");
		}
		else if (num3 > num2 && num3 > num1){
			System.out.println( num3 + " is the biggest number\nWhich was your third number");
		}
		System.out.println("______________________________________________________________________________");
		//SMALLLL
		if (num1 < num2 && num1 < num3){
			System.out.println( num1 + " is the smallest number\nWhich was your first number");
		}
		else if (num2 < num3 && num2 < num1){
			System.out.println( num2 + " is the smallest number\nWhich was your first number");
		}
		else if (num3 < num2 && num3 < num1){
			System.out.println( num3 + " is the smallest number\nWhich was your third number");
		}
	}
}
