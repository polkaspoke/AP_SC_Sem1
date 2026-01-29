/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;
import java.util.Random;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		int ran = (int)(Math.random()*1000);
		System.out.print("Pick a number between 1 - 1000:"); 
		int num = sc.nextInt();
		
		if (num == ran){
			System.out.println("You got it right! The number was " + ran);
		}
		else{
			System.out.println("You didnt get the number, it was " + ran);
		}
	}
}
