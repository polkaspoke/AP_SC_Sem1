/*
 *	Author:
 *  Date:
 * 	Collaborator: 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("What is your first number?");
		int num1 = sc.nextInt();
		
		System.out.println("What is your second number?");
		int num2 = sc.nextInt();
		
		double prent = num1 % 2.0;
		double prent1 = num1 % 3.0;
		double prent2 = num1 % 5.0;
		double prent3 = num1 % 7.0;
		
		double rent = num2 % 2.0;
		double rent1 = num2 % 3.0;
		double rent2 = num2 % 5.0;
		double rent3 = num2 % 7.0;
		
		System.out.println("\n______________________________________________________________________________________________________________ \n");
		
		if (prent == 0){
			System.out.println(num1 + " is even");
		}
		else{
			System.out.println(num1 + " is odd");
		}
		
		if (rent1 == 0){
			System.out.println(num1 + " is divisable by 3");
		}
		else if (rent2 == 0){
			System.out.println(num1 + " is divisable by 5");
		}
		else if (rent3 == 0){
			System.out.println(num1 + " is divisable by 7");
		}
		else {
			System.out.println(num1 + " is not divisible by 3, 4, or 5!");
			
		}
		System.out.println("\n______________________________________________________________________________________________________________ \n");
		if (rent == 0){
			System.out.println(num2 + " is even");
		}
		else{
			System.out.println(num2 + " is odd");
		}
		
		if (prent1 == 0){
			System.out.println(num2 + " is divisable by 3");
		}
		else if (prent2 == 0){
			System.out.println(num2 + " is divisable by 5");
		}
		else if (prent3 == 0){
			System.out.println(num2 + " is divisable by 7");
		}
		else {
			System.out.println(num2 + " is not divisible by 3, 4, or 5!");
		}
		
	}
}
