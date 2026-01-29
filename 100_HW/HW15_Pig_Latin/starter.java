/*
   * Author:
   * Date:
   * Collaborator(s):
*/

import java.util.Scanner;

class starter {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the prs you want to translate: ");
        String prs = sc.nextLine() + " ";
        System.out.println("You're translating " + prs);
        
        String outprs = "";
        
        while (prs.indexOf(" ") != -1) {
            int spaceIndex = prs.indexOf(" ");
            String currentWord = prs.substring(0, spaceIndex);
            
            if ("aeiouAEIOU".indexOf(currentWord.substring(0, 1)) == -1) { 
                if ("aeiouAEIOU".indexOf(currentWord.substring(1, 2)) == -1) { 
                    currentWord = currentWord.substring(2) + currentWord.substring(0, 2) + "ay ";
                }
                else {
                    currentWord = currentWord.substring(1) + currentWord.substring(0, 1) + "ay ";
                }
            }
            else { // Vowel
                currentWord = currentWord + "way ";
            }
            
            prs = prs.substring(spaceIndex + 1);
            System.out.print(currentWord);
        }
        System.out.println();
    }
}