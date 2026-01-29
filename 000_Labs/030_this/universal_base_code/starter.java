/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;

class starter {
	public static String randName(){
		int rand = (int)(Math.random()*7);
		switch(rand){
			case 0: return "Dopey"; 
			case 1: return "Bashful";
			case 2: return "Grumpy";
			case 3: return "Sleepy";
			case 4: return "Sneezy";
			case 5: return "Happy";
			case 6: return "Doc";
            default: return "Happy";
		}
	}

	public static void main(String args[]) {
		// Your code goes below here
		int num = (int)(Math.random()* 150 + 1);
		PooleDwarf one = new PooleDwarf(randName(), num);
		PooleDwarf two = new PooleDwarf(randName(), num);
		PooleDwarf three = new PooleDwarf(randName(), num);
		PooleDwarf four = new PooleDwarf(randName(), num);
		PooleDwarf five = new PooleDwarf(randName(), num);
		PooleDwarf six = new PooleDwarf(randName(), num);
		PooleDwarf sev = new PooleDwarf(randName(), num);
		
		if (one.getName() == two.getName()){
			System.out.println("One and two have the same name");
		}
		if (one.getName() == three.getName()){
			System.out.println("One and three have the same name");
		}
		if (one.getName() == four.getName()){
			System.out.println("One and four have the same name");
		}
		if (one.getName() == five.getName()){
			System.out.println("One and five have the same name");
		}
		if (one.getName() == six.getName()){
			System.out.println("One and six have the same name");
		}
		if (one.getName() == sev.getName()){
			System.out.println("One and seven have the same name");
		}
	}
}
