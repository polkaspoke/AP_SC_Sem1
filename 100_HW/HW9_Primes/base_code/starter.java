/*
 *	Author:
 *  Date:
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("What number wold you like to know the primes of?");
		int num = sc.nextInt();
		System.out.println("Is it Prime?");
		checkPrime(num);
		System.out.println("Primes:");
		printPrimes(num);
	}
	public static void checkPrime(int a){
		int con = a;
		con = con - 1;
		while (con != 1){
			if (a % con == 0){
				System.out.println("Is is not Prime");
				return;
			}
			con = con -1;
			
		}
		System.out.println("Is is Prime");
		
	}
	public static void printPrimes(int a) {
    int con1 = a;
    while (con1 >= 2) { 
        int con = con1 - 1;
        boolean pim = true;

        while (con >= 2) {
            if (con1 % con == 0) {
                pim = false;
                break; 
            }
            con = con - 1;
        }

        if (pim) {
            System.out.println(con1);
        }

        con1 = con1 - 1;
    }
}
}
