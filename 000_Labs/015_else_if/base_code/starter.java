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
		else if (num > ran){
			System.out.println("Your guess was bigger than the actial number, which was " + ran);
		}
		else if (num < ran){
			System.out.println("Your guess was smaller than the actial number, which was " + ran);
		}
	}
}
