/*
 *	Author:
 *  Date:
 *	Collaborator(s):
*/

import pkg.*;
import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		//I kinda deleted the first cuple before i saw what you put in GC, I can redo the cod eif u need me to.
		String word1 = Cipher.keyedEncode("u4y i1e i5 i6ita5c 314c1i66e1 i5f by6i5 hea5c zbi58 u4y", 27);
		System.out.println(word1);
		String word = Cipher.keyedEncode("amlb mfhp7fcj jlgq fo tap s9a bjlslql aflipa lb hlg9b 210z t9ct", 16);
		System.out.println(word);
		
		Scanner sc = new Scanner(System.in);
		System.out.println("What is the message you would like to incode?");
		String cod = sc.nextLine();
		String cod1 = Cipher.encode(cod);
		System.out.println(cod1);
		
	}
}
