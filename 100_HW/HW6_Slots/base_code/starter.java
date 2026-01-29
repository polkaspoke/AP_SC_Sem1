/*
 *	Author:
 *  Date:
 * 	Collaborator(s): 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Slot Machine Rules: \n1. Each player starts with $100.\n2. Input a wager less than your total amount of money.\n3. The slot machine will roll 3 numbers from 1 to 10.\n   a. If two numbers match, you double your money.\n   b. If three numbers match, you triple your money.\n   c. If none match, you lose your money.\n--------------------------------------------------");
		int con = 100;
		
		while (con >= 1){
			System.out.println("Would you like to play the slots? (Yes/yes/Y/y): ");
			String qu = sc.nextLine();
			if(qu.equals ("Yes") || qu.equals ("yes") || qu.equals ("Y") || qu.equals ("y")){
				int qu2 = 0;
				System.out.println("You have "+con + "$ How much would you like to wager? ");
				qu2 = sc.nextInt();
				while(qu2 < 0){
					System.out.println("Invalid number, please choose and integer value:");
					System.out.println("You have "+con + "$ How much would you like to wager? ");
					qu2 = sc.nextInt();
				}
				int num1 = (int)(Math.random()*10);
				int num2 = (int)(Math.random()*10);
				int num3 = (int)(Math.random()*10);
				System.out.println("\n" + "--SLOT MACHINE--\n" + " " + num1 + "  |  " + num2 + "  |  " + num3 + "\n----------------\n");
				
				if((num1 == num2) || (num2 == num1) || (num3 == num1) || (num2 == num3) || (num3 == num2)){
					con = con * 2;
					System.out.println("Money doubled!");
					System.out.println("You have "+con +"$ left ");
				}
				else if((num1 == num2) && (num1 == num3)){
					con = con * 3;
					System.out.println("Money tripled!!!");
					System.out.println("You have "+con +"$ left ");
				}
				else{
					con = con - qu2;
					System.out.println("Money lost :(");
					System.out.println("You have "+con +"$ left ");
				}
				System.out.println("--------------------------------------------------------");
				
			}
			else if(qu.equals ("No") || qu.equals ("no") || qu.equals ("N") || qu.equals ("n")){
				System.out.println("You have left with "+con + "$ Congrats!");
			}
			
		}
		
	}
}
