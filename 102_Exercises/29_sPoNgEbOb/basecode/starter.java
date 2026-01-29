/*
	Author:
	Date:
*/
import java.util.*;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("What is your sentance?");
		String sen = sc.nextLine();

		int con0 = 0;
		int con00 = 0;
		
		
		int con1 = 0;
		int con2 = 0;
		int me = sen.length();
		
		
		System.out.println("Here it is in sponge-bob-ish:");
		while(true){
			if(con2 % 2 != 0){
				String huhh = sen.substring(con1, con1 + 1).toLowerCase();
				System.out.print(huhh);
			}
			else{
				String huh = sen.substring(con1, con1 + 1).toUpperCase();
				System.out.print(huh);
			}
			
			char huh2 = sen.charAt(con1);
			char huh3 = ' ';
			
			if(huh2 == huh3){
				con2 = 0;
			}
			
			con1++;
			if(con1 == me){
				break;
			}
			
			con2 ++;
			con0 ++;
			con00 ++;
		}

	}
}
