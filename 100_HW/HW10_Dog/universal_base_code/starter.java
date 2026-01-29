/*
 *	Author:
 *  Date:
 *	Collaborator(s): 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		// Your code goes below here - ok
		Dog Jim = new Dog("Jim");
		Jim.setAge(5);
		
		Dog Ricardo = new Dog(("Ricardo"),("Chihuahua"));
		
		boolean slee = Jim.isSleeping();
		if(slee == true){
			System.out.println("Your doggo " + Jim.getName() + " is sleeping!");
		}
		else if(slee == false){
			Jim.bark();
		}
		
		if(slee == false){
			Ricardo.bark();
		}


	}
}
