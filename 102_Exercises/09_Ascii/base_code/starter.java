/*
 *	Author:
 *  Date:
 *	Collaborator(s): 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("What would you like? An animal, object, or face");
		String word = sc.nextLine();
		
		if(word.equals("Animal") || word.equals("animal")){
			System.out.println("> W <");
		}
		else if (word.equals("Object") || word.equals("object")){
			System.out.println("  ___\n |  || \n  || \n  || ");
		}
		else if (word.equals("Face") || word.equals("face")){
			System.out.println(" (.  ________  .     )    <(67)    ");
		}
	}
}
