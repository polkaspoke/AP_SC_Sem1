/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;
import java.util.Random;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("What is your name? ");
		String name = sc.nextLine();
		
		System.out.println("What is your title? Ex: Slayer of Dragons");
		String title = sc.nextLine();
		
		//CLASS
		System.out.println("Would you like to be a Wizard, Warrior, or Rogue?");
		String per = sc.nextLine();
		
		if (per.equals("Warrior") || per.equals("warrior")){
			System.out.println("You've chosen the Warrior! For honor!\n");
		}
		else if (per.equals("Wizard") || per.equals("wizard")){
			System.out.println("You've chosen the Wizard! Excelsior!\n");
		}
		else if (per.equals("Rouge") || per.equals("rouge")){
			System.out.println("You've chosen the Rogue! How cunning!\n");
		}
		
		
		//POINTS
		int poi = 20;
		System.out.println("You have 20 skill points to spend in the following: Strength, Dexterity, Intelligence, and Charisma. Spend them wisely.\n");
		
		//STR
		System.out.println("Strength (1-10):");
		int str = sc.nextInt();
		if (str < 11 && (poi > 1)){
			poi = poi - str;
			
			if(str <= 0){
				poi = poi + str;
				System.out.println("Please input a positive value.");
				System.out.println("Charisma (1-10):");
				str = sc.nextInt();
				poi = poi - str;
				System.out.println("You have " + poi + " points left to spend\n");
			}
			if (str >= 0){
				System.out.println("You have " + poi + " points left to spend\n");
			}
		}
		else{
			System.out.println("Please input a smaller value.");
			System.out.println("Strength (1-10):");
			str = sc.nextInt();
			poi = poi - str;
			System.out.println("You have " + poi + " points left to spend\n");
		}
		
		//DEX
		System.out.println("Dexterity (1-10):");
		int dex = sc.nextInt();
		if (dex < 11 && (poi > 1)){
			poi = poi - dex;
			
			if(dex <= 0){
				poi = poi + dex;
				System.out.println("Please input a positive value.");
				System.out.println("Charisma (1-10):");
				dex = sc.nextInt();
				poi = poi - dex;
				System.out.println("You have " + poi + " points left to spend\n");
			}
			if (dex >= 0){
				System.out.println("You have " + poi + " points left to spend\n");
			}
		}
		else{
			System.out.println("Please input a smaller value.");
			System.out.println("Dexterity (1-10):");
			str = sc.nextInt();
			dex = poi - dex;
			System.out.println("You have " + poi + " points left to spend\n");
		}
	
		//INT
		System.out.println("Intelligence (1-10):");
		int in = sc.nextInt();
		if (in < 11 && (poi > 1)){
			poi = poi - in;
			
			if(in <= 0){
				poi = poi + in;
				System.out.println("Please input a positive value.");
				System.out.println("Charisma (1-10):");
				in = sc.nextInt();
				poi = poi - in;
				System.out.println("You have " + poi + " points left to spend\n");
			}
			if (in >= 0){
				System.out.println("You have " + poi + " points left to spend\n");
			}
			
		}
		else{
			System.out.println("Please input a smaller value.");
			System.out.println("Intelligence (1-10):");
			in = sc.nextInt();
			poi = poi - in;
			System.out.println("You have " + poi + " points left to spend\n");
		}
		
		//CHR
		System.out.println("Charisma (1-10):");
		int chr = sc.nextInt();
		if (chr < 11 && (poi > 1)){
			poi = poi - chr;
			
			if(chr <= 0){
				poi = poi + chr;
				System.out.println("Please input a positive value.");
				System.out.println("Charisma (1-10):");
				chr = sc.nextInt();
				poi = poi - chr;
				System.out.println("You have " + poi + " points left to spend\n");
			}
			if (in >= 0){
				System.out.println("You have " + poi + " points left to spend\n");
			}
		}
		else{
			System.out.println("Please input a smaller value.");
			System.out.println("Charisma (1-10):");
			chr = sc.nextInt();
			poi = poi - chr;
			System.out.println("You have " + poi + " points left to spend\n");
		}
		
		//FINAL PRINT OUT:
		System.out.println("_____________________________________________________________________________________");
		System.out.println("You are " + name + " the " + title + " of CVHS");
		System.out.println("You're a " + per + " with the following stats:");
		System.out.println("Strength - " + str);
		System.out.println("Dexterity - " + dex);
		System.out.println("Intelligence - " + in);
		System.out.println("Charisma - " + chr);
		
		
	}
}
