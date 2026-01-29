/*
 *	Author:
 *  Date:
*/
import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		String[] tvChars = {
			"Walter White", "Jesse Pinkman", "Saul Goodman", "Rick Grimes",
			"Eleven", "Michael Scott", "Dwight Schrute", "Jim Halpert",
			"Leslie Knope", "Ron Swanson", "Ted Lasso", "BoJack Horseman",
			"Homer Simpson", "Bart Simpson", "Peter Griffin", "Stewie Griffin",
			"Sheldon Cooper", "Geralt (Netflix)", "Wednesday Addams", "Joe Goldberg"
		};

		System.out.println("---------------------------------------------");
		printArray(tvChars);
		System.out.println("---------------------------------------------");
		leftShift(tvChars);
		//printArray(tvChars);
		System.out.println("---------------------------------------------");

		/*
		printArray(tvChars);
		System.out.println("---------------------------------------------");
		leftShift(tvChars, 5);
		printArray(tvChars);
		System.out.println("---------------------------------------------");
		*/
	}

	public static void printArray(String[] arr){
		for(int num = 0; num < (arr.length -1); num++){
			System.out.println(num + ". " + arr[num]);
		}

	}

	public static void leftShift(String [] arr){
		String wo1;
		String wo2;
		for(int num = 0; num < (arr.length -1); num++){
			wo1 = arr[num];
			wo2 = arr[(num +1)];
			wo1 = wo2;
			System.out.println(wo1);
			
		}
	}

	public static void leftShift(String [] arr, int num){

	}
}
