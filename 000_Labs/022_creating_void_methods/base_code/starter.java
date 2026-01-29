/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;

class starter {
	
	public static void one(String x, String y){
		System.out.println(x + "\n" + x + " " + y);
		return;
	}
	
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Write a sentence!");
		String s1 = sc.nextLine();
		System.out.println("Write second a sentence!");
		String s2 = sc.nextLine();
		one(s1,s2);




		
	}
}
