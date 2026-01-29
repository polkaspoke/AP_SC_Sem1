/*
 *	Author:
 *  Date:
 * 	Collaborator(s): 
*/

import java.util.*;

class starter {
	public static void main(String args[]) {
		int arr[] = new int[20];
		
		System.out.println("----------------------------------------");
		System.out.println("here are the numbers:");
		int con = 0;
		while (con < arr.length) {
		    arr[con] = (int)(Math.random() * (10 - 1)) + 1;
		    System.out.print(arr[con] + " ");
		    con++;
		}
		
		//TARGET IN A ROW
		System.out.println("\n----------------------------------------");
		int target = (int)(Math.random() * (10 - 1)) + 1;
		for(int num = 0; num < (arr.length -1); num++){
			int num1 = arr[num];
			int num2 = arr[(num +1)];
			if (num1 == num2 && target == num1){
				System.out.println("Two of the target (" + (target) + ") in a row found at indexes " + num + " and " + (num +1) );
			}
		}
		
		//ROWS
		System.out.println("\n----------------------------------------");
		for(int num = 0; num < (arr.length -1); num++){
			int num1 = arr[num];
			int num2 = arr[(num +1)];
			if (num1 == num2){
				System.out.println("Two " + num1 + "s in a row found at indexes " + num + " and " + (num +1) );
			}
		}

	}
}
