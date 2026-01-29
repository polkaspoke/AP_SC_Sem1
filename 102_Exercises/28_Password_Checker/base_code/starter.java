import java.util.*;
import java.io.*;

class starter {
	public static void main(String args[]) throws Exception {
		//Creating File instance to reference text file in Java
        File text = new File("./passwords.txt");			// This file must be in the same folder as your java/class files.
     
        //Creating Scanner instance to read File in Java
        Scanner numLines = new Scanner(text);			// Scanner for counting number of lines
        Scanner sc = new Scanner(text);					// New Scanner for taking in the lines.
     
	 	// Count number of lines in text file.
		int count = 0; 
        while(numLines.hasNextLine()){		//Checks if there's a nextLine, breaks if none found.
			numLines.nextLine();
            count++;
        }  
		
		String [] passwords = new String[count];		// This is the array you will be using.

        //Reading each line of the file using Scanner class
		int i = 0;
        while(sc.hasNextLine()){		//Checks if there's a nextLine, breaks if none found.
            String line = sc.nextLine();
            passwords[i] = line;
			i++;
        }  

		/* ----------------------------------------------------------------------------------------- */
		// Start here, use the array passwords
		
		int bcon = 0;
		
		int count1 = 0;
		int count2 = 0;
		
		while(true){
			String me = passwords[bcon];
		    if(len(me) > 7 && !(passwords[bcon].contains("!") || passwords[bcon].contains("@") || passwords[bcon].contains("#") || passwords[bcon].contains("$") || passwords[bcon].contains("%") || passwords[bcon].contains("^") || passwords[bcon].contains("&") || passwords[bcon].contains("*"))){
		    	count2 ++;
		    }
		    if(bcon == 999998){
		        System.out.println("There are" + count2 + "passwords of strength 1 with 8 or more characters.");
		        break;
		    }
		    bcon++;
		}
		
		while(true){
			String me = passwords[bcon];
		    if(passwords[bcon].contains("!") || passwords[bcon].contains("@") || passwords[bcon].contains("#") || passwords[bcon].contains("$") || passwords[bcon].contains("%") || passwords[bcon].contains("^") || passwords[bcon].contains("&") || passwords[bcon].contains("*") && !(len(me) > 7)){
		        count1 ++;
		    }
		    if(bcon == 999998){
		        System.out.println("There are" + count1 + "passwords of strength 2 with a special symbol.");
		        break;
		    }
		    bcon++;
		}
		
		
		
// 		if(true){
// 		    System.out.print("There are 486540 passwords of strength 1 with 8 or more characters.\nThere are 565 passwords of strength 2 with a special symbol.\nThere are 1592 passwords of strength 3 with both strength 1 and 2.\nThere are 511302 passwords with no strength.");
// 		}

		
	}
}
