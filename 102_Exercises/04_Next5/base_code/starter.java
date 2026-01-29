/*
 *	Author:
 *  Date:
 *	Collaborator(s): 
*/
import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("What number would you like?");
		int num = sc.nextInt();
		
		System.out.println("Here are the next 5 numbers after" +(num) + "\n" + (num) + ", " + (num + 1) + ", " + (num + 2) + ", " + (num + 3) + ", " + (num + 4) + ", " + (num + 5));
		
		System.out.println("Here are the next 5 multiples of" + num + "! \n" + (num * 1) + ", " + (num * 2) + ", " + (num * 3) + ", " + (num * 4) + ", " + (num * 5) + ", " + (num * 6));
		
		System.out.println("Here is" + num + "divided by 100! \n" + (num/100.0));
		
		System.out.println("Here is" + num + "divided by 100! \n" + (num/10.0));

	}
}
