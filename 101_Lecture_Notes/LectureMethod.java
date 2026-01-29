/* 
    Lecture note example - Methods
*/
import java.util.Scanner;

class LectureMethod{
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("give me a number");
        int num1 = sc.nextInt();
        System.out.println("give me a second number");
        int num2 = sc.nextInt();
        System.out.println("______________________________________________\nSQU:");
        
        //Way 1
        int num1squ = squ(num1);
        System.out.println(num1squ);
        
        //Way 2
        System.out.println(squ(num1));
        
        System.out.println("______________________________________________\nRUNS:");
        
        //runs
        System.out.println(abs(num1));
	}
	public static int squ(int a){
	    int sum = a * a;
	    return sum;
	}
	public static int abs(int a){
	    if (a < 0){
	        a = a * -1;
	    }
	    return a;
	}
}