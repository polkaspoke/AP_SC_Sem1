/*
 *  Author: MEEEEE :)))))))
 *  Date: I DUNNO
 */

import pkg.*;
import java.util.Scanner;

class starter {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("What is the sentence?");
        String str = sc.nextLine();

        System.out.println("-------------------------------------------------------------------------");
        System.out.println("Here it is backwards:");
        
        //str.indexOf(" ") != -1
        
        int num = str.lastIndexOf(" ");
        String hu = str.substring(num);
        String hu2 = str;
        
        String ans = "";
        
        while(str.indexOf(" ") != -1){
            int space = str.indexOf(" ");
            String word = str.substring(0, space);
            str = str.substring(space + 1);
            ans = word + " " + ans;
            if(str.indexOf(" ") == -1){
                System.out.print(hu +" "+ ans +"\n");
            }
        }
        System.out.println("-------------------------------------------------------------------------");
        System.out.println("Here it is forwards:");
        System.out.println(hu2);
    }
}
