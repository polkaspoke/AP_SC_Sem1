/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.*;

class starter {
	public static void main(String args[]) {
		ArrayList <String> arr = new ArrayList<String>();
		
		Scanner sc = new Scanner(System.in);
		System.out.println("how many cookies?");
		int coo = sc.nextInt();
		
		for(int x = 0; x < coo; x++){
			arr.add(x, "Cookie");
		}
		
		for(int x = 0; x < coo; x++){
			System.out.println(arr.get(x));
		}



	}
}
