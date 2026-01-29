/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		int num = (int)(Math.random()*1000);
		
		System.out.println("Please enter a number between 1 and 1000:");
			int guess = sc.nextInt();
			if(guess == (num)){
				System.out.println("You got it!");
			}
			else if(guess > num){
				System.out.println("Your guess is to big");
			}
			else if(guess < num){
				System.out.println("Your guess is too small");
			}
		
		while(guess != num){
			System.out.println("Please enter a number between 1 and 1000:");
			guess = sc.nextInt();
			if(guess == (num)){
				System.out.println("You got it!");
			}
			else if(guess > num){
				System.out.println("Your guess is to big");
			}
			else if(guess < num){
				System.out.println("Your guess is too small");
			}
		}
		
		



		
	}
}
