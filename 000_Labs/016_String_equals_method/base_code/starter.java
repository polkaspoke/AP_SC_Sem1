/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;
import java.util.Random;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Would you like to be a Wizard, Warrior, or Rogue? ");
		String per = sc.nextLine();
		
		if (per.equals("Warrior") || per.equals("warrior")){
			System.out.println("You've chosen the Warrior! For honor!");
		}
		else if (per.equals("Wizard") || per.equals("wizard")){
			System.out.println("You've chosen the Wizard! Excelsior!");
		}
		else if (per.equals("Rouge") || per.equals("rouge")){
			System.out.println("You've chosen the Rogue! How cunning!");
		}
	}
}
