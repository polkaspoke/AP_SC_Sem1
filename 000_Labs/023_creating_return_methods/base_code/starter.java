/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;

class starter {
	
	public static void pow(int a, int b){
		int con = b;
		int num = a;
		if (b == 0){
			System.out.println("Your number is: 1");
		}
		else if (b == 1){
			System.out.println("Your number is: " + a);
		}
		else while(con > 1){
			num = num * a;
			con = con - 1;
			if (con == 1){
				System.out.println("Your number is: " + num);
			}
		}
		
	}
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("What is your base number?");
		int num1 = sc.nextInt();
		System.out.println("What is your exponent number?");
		int num2 = sc.nextInt();
		pow(num1,num2);



		
	}
}
