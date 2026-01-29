/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Input your name:");
		String name = sc.nextLine();
		System.out.println("How many times would you like it printed? :");
		int num = sc.nextInt();
		System.out.println("-----------------------------------------");
		int con = 0;
		while(num != 0){
			con = con + 1;
			System.out.println(con + ". Ira");
			num = num - 1;
			
		}



		
	}
}
