/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a first name and last name with a space in the middle.");
		String URMOM = sc.nextLine();
		
		int SUCKMYDIH = URMOM.indexOf(" ");
		String IWANTPUHINMYMOUTH = URMOM.substring(SUCKMYDIH);
		
		System.out.println("The last name is:" + IWANTPUHINMYMOUTH);
	}
}
