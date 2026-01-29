/*
 *	Author:  Ira Schpok
 *  Date: Idk maybe like 9/4/25 or somthin
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		
		int first = Math.max(13 - 6 * 11, 30 % 7 * (-2));
		double second = Math.sqrt(3 * 8 + 31 % 7);
		double thi = Math.pow(37 / 3, 35 % 21);
		int fore = (int) Math.max(Math.pow(2, 14 % 3), Math.sqrt(2 * 6));
		System.out.println(" Maximum = " + first + "\n Square root = " + second + "\n Power = " + thi + "\n Max = " + fore); 
		
		Scanner sc = new Scanner(System.in);
		System.out.println("What is the first number you like to convert (x)"); 
		double num1 = sc.nextDouble();
		System.out.println("What is the second number you like to convert (y)"); 
		double num2 = sc.nextDouble();
		double ans1 = Math.max(num1, num2);
		System.out.println("Max = " + ans1);
		
		double ans2 = Math.sqrt(num1);
		System.out.println("Square root of x = " + ans2);
		
		double ans3 = Math.pow(num2, num1);
		System.out.println("Power of y to x = " + ans2);
		
		
	}
}
