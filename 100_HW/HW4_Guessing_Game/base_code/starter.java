/*
 *	Author:
 *  Date:
 * 	Collaborator:
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("The goal of the game is to guess a word with two hints!");
		
		int num = (int)(Math.random()*3);
		
		if (num == 0 ){
			System.out.println("It's a furry animal!");
			String guess = sc.nextLine();
			if (guess.equals("cat") || guess.equals("Cat")){
				System.out.println("That right!");
			}
			else{
				System.out.println("One more chance! Here is one last hint: It's a animal that people often keep in their houses");
				guess = sc.nextLine();
				if (guess.equals("cat") || guess.equals("Cat")){
					System.out.println("You got it! Woo!");
				}
				else{
					System.out.println("Wrong :(. The asnwer was cat.");
				}
			}
			
		}
		else if (num == 1){
			System.out.println("It's a fruit!");
			String guess = sc.nextLine();
			if (guess.equals("apple") || guess.equals("Apple")){
				System.out.println("That right!");
			}
			else{
				System.out.println("You sadly didn't guess right, here's another hint! It's a red fruit!");
				guess = sc.nextLine();
				if (guess.equals("apple") || guess.equals("Apple")){
					System.out.println("You got it! Woo!");
				}
				else{
					System.out.println("Wrong :(. The asnwer was apple.");
				}
			}
		}
		else if (num == 2){
			System.out.println("It's a planet in our solar system! What is your guess?");
			String guess = sc.nextLine();
			if (guess.equals("earth") || guess.equals("Earth")){
				System.out.println("That right!");
			}
			else{
				System.out.println("You sadly didn't guess right, here's another hint! It's a largy blue planet!");
				guess = sc.nextLine();
				if (guess.equals("earth") || guess.equals("Earth")){
					System.out.println("You got it! Woo!");
				}
				else{
					System.out.println("Wrong :(. The asnwer was earth.");
				}
			}
		}
		
	}
}
