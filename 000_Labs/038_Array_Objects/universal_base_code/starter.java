/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.*;

class starter {
	public static void main(String args[]) {
		Wizard[] arr = new Wizard[100]; 
		Warrior[] arr2 = new Warrior[100]; 
		
		//Wizaards
		for(int num = 99; num >= 0; num --){
			arr[num] = new Wizard();
		}
		
		//Wariiors
		for(int num = 99; num >= 0; num --){
			arr2[num] = new Warrior();
		}
		
		//THE FIGHT BEGAINADS
		int wiz = 0;
		int war = 0;
		
		while(true){
			arr[wiz].attack(arr2[war]);
			arr2[war].attack(arr[wiz]);
			if(arr[wiz].isDead() == true){
				wiz++;
			}
			if(arr2[war].isDead() == true){
				war++;
			}
			
			if(wiz == 100){
				System.out.println("Warriors Win" +" with " + (100 - war) + " left in their army.");
				break; 
			}
			if(war == 100){
				System.out.println("Wizards Win" +" with " + (100 - wiz) + " left in their army.");
				break;
			}
		}

	}
}
