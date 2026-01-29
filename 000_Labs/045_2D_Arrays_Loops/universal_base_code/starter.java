/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void total(int [][] arr, int row, int col){
		double ans1 = 0;
		
		for(int i = 0; i < row -1; i++){
			for(int j = 0; j < col -1; j++){
				ans1 = ans1 + arr[i][j];
			}
		}
		System.out.println("The overall average is: " + ans1/(row*col));
	}
	public static void print(int [][] arr, int row, int col){
		System.out.println("--------------------------");
		for(int i = 0; i < row -1; i++){
			System.out.print("\n");
			for(int j = 0; j < col -1;j++){
				System.out.print(arr[j][i] + " ");
			}
		}
		System.out.println("--------------------------");
	}
	
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("How many rows would you like for your 2D array?");
		int row = sc.nextInt();
		System.out.println("How many columns would you like for your 2D array?");
		int col = sc.nextInt();
		
		row ++;
		col ++;
		
		int [][] arr = new int[row] [col];
		
		System.out.println("Heres ur dumb ahh array twih:");
		System.out.println("--------------------------");
		
		int j = 0;
		
		for(int i = 0; i < row -1; i++){
			for(j = 0; j < col -1;j++){
				arr[j][i] = (int) (Math.random() * 9) + 1;
			}
		}
		
		for(int i = 0; i < row -1; i++){
			System.out.print("\n");
			for(j = 0; j < col -1;j++){
				System.out.print(arr[j][i] + " ");
			}
		}
		System.out.println("\n--------------------------");
		
		System.out.println("What row would you like to get the average of?");
		int go = sc.nextInt();
		
		go = go -1;
		double ans1 = 0;
		
		for(int i = 0; i < row -1; i++){
			
			ans1 = ans1 + arr[i][go];
		}
		
		// System.out.println(ans1);
		// System.out.println(row);
		
		System.out.println("The average is: " + ans1/row);
		total(arr, row, col);
		print(arr, row, col);
		
		
	}
}

