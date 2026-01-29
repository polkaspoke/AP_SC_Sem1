/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		int num1 = (int)(Math.random() * (200 - 51) + 51);
		int[] arr = new int[num1]; 
		
		int con = 0;
		while (con < arr.length) {
		    arr[con] = (int)(Math.random() * (100 - 1)) + 1;
		    //System.out.println(arr[con]);
		    con++;
		}
		System.out.println("----------------------------------------");
		
		
		//LOW
		int lowLoop = 100;
		con = 0;
		while (con < arr.length) {
		    int test = arr[con];
		
		    if (test < lowLoop) {
		        lowLoop = test;
		    }
		
		    con++;
		}
		
		System.out.println("Lowest number: " + lowLoop);
		
		
		//HIGH
		int hiLoop = 1;
		con = 0;
		while (con < arr.length) {
		    int test = arr[con];
		
		    if (test > hiLoop) {
		        hiLoop = test;
		    }
		
		    con++;
		}
		
		System.out.println("Highest number: " + hiLoop);
		
		//AVERAGE
		int AvNum = 0;
		con = 0;
		while (con < arr.length) {
		    AvNum = AvNum + arr[con];
		    con++;
		}
		
		System.out.println("Average: " + (AvNum)/(arr.length -1));
		
		//ELEMENT #
		System.out.println("Number of elements: " + (arr.length -1));
	}
}
