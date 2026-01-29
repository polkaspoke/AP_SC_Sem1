/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		// Your code goes below here
		//BaseClass test = new BaseClass();
		int [] arr = new int[10];
		
		int con = 0;
		int con2 = 9;
		while (con < 10){
			arr[con] = con2;
			con ++;
			con2 --;
		}
		con = 0;
		while (con < 10){
			System.out.println(arr[con]);
			con ++;
		}
		


		
	}
}
