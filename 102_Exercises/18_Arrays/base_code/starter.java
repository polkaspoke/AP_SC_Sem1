/*
 *	Author:
 *  Date:
*/
import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		//Part 1
		int [] arr2 = new int[1001];
		
		int conHU = 3;
		int con = 0;
		int con2 = 1000;
		while (con < 1001){
			arr2[con] = conHU;
			con ++;
			con2 --;
			conHU = conHU + 3;
		}
		con = 0;
		while (con < 1001){
			System.out.println(arr2[con]);
			con ++;
		} 
		
		
		
		//Part 2
		int [] arr = new int[1001];
		
		int con = 0;
		int con2 = 1000;
		while (con < 1001){
			arr[con] = con2;
			con ++;
			con2 --;
		}
		con = 0;
		while (con < 1001){
			System.out.println(arr[con]);
			con ++;
		} 
	}
}
