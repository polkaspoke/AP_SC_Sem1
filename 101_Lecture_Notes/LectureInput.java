/*
    Lecture note example - Input!!
*/
import java.util.Scanner;
class LectureInput{
    public static void main(String args[]) {
        String line = "____________________________________________________________________________________________________________________________";
		Scanner sc1 = new Scanner(System.in);
		double b = 5234.5;
		double f = 3123.45;
		double t = 486.35;
		double p = 9455.8;
		double s = 122.99;
		
		System.out.println("What is the name for the order?");
		String name = sc1.nextLine();
		System.out.println("Here is the Menu " + name + "\n" + line);
		
        System.out.println("55 burgers 55 fries 55 tacos 55 pies 55 cokes 100 tater tots 100 pizzas 100 tenders 100 meatballs Resurant Menu:");
        System.out.println(" Burger ................ 5234.5 $ \n Fries ................ 3123.45 $ \n Tacos ................ 4876.35 $ \n Pies .................. 9455.8 $ \n Soda .................. 122.99 $");
        System.out.println(line + " \nHow many of each would you like?");
        System.out.print("Burger: \n");
        int first = sc1.nextInt();
        System.out.print("Fries: \n");
        int sec = sc1.nextInt();
        System.out.print("Taco: \n");
        int thi = sc1.nextInt();
        System.out.print("Pies: \n");
        int fore = sc1.nextInt();
        System.out.print("Soda: \n");
        int fith = sc1.nextInt();
        
        double first1 = b * first;
        double sec1 = f * sec;
        double thi1 = t * thi;
        double fore1 = p * fore;
        double fith1 = s * fith;
        
        double ans = (first1 + sec1 + thi1 + fore1 + fith1);
        System.out.println("Your toatal is " + ans + "$");
        System.out.println("what precent woud you like to tip?");
        double  tip = sc1.nextDouble();
        tip = ans * (tip/100);
        System.out.println(line);
        System.out.println("Here is your receipt:");
        System.out.println("Thank you for choosing 55 burgers 55 fries 55 tacos 55 pies 55 cokes 100 tater tots 100 pizzas 100 tenders 100 meatballs Resturant " + name);
        
        System.out.println(first + " X Burgers = " + first1);
        System.out.println(sec + " X Fries = " + sec1);
        System.out.println(thi + " X Tacos = " + thi1);
        System.out.println(fore + " X Pies = " + fore1);
        System.out.println(fith + " X soda = " + fith1);
        System.out.println("Your grand toal is: " + (tip + ans) +"$");
        
        
        
	}
}
