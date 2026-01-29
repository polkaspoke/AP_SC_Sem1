/*
 *	Author:  
 *  Date: 
*/

import java.util.*;

class starter {

	public static void main(String args[]) {

		String[] letters = {
            "a","b","c","d","e","f","g","h","i","j",
            "k","l","m","n","o","p","q","r","s","t",
            "u","v","w","x","y","z"
        };
        
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter a word that you'd like to hide in a crossword:");
        String word = sc.nextLine().toLowerCase();

        int row = word.length() + 5;
        int col = word.length() + 5;

        String[][] arr = new String[row][col];

        for(int i = 0; i < row; i++){
			for(int j = 0; j < col; j++){
				arr[i][j] = letters[(int)(Math.random() * 26)];
			}
		}


        int row2 = (int)(Math.random() * row);
        int col2 = (int)(Math.random() * (col - word.length()));
        
        int con = 0;
        while(con < word.length()){
        	arr[row2][col2 + con] = word.substring(con, con + 1);
        	con++;
        }

        System.out.println("\n\n\n\n\n\n\n\n\n\n----- Crossword Puzzle -----");
        for(int i = 0; i < row; i++){
			for(int j = 0; j < col; j++){
				System.out.print(arr[i][j] + " ");
			}
			System.out.println();
		}
	}
}
