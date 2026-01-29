package pkg;
import java.util.Scanner;
import java.util.Random;


public class Spiderman {
	String actor;		// What's the actors name?
	int age;			// What's the age of the actor?
	String villain;		// Who's the arch nemesis of this Spiderman?


	// Create constructors for each combination of actor/age/villain. Use the defaults above if not an input parameter.
	public Spiderman(){
		actor = ("unknown");
		age = 0;
		villain = ("unknown");
	}
	public Spiderman(String a, int o){
		actor = a;
		age = o;
		villain = ("unknown");
	}
	public Spiderman(String a, String v){
		actor = a;
		age = 0;
		villain = v;
	}
	public Spiderman(int o, String v){
		actor = ("unknown");
		age = o;
		villain = v;
	}
	public Spiderman(String a, int o, String v){
		actor = a;
		age = o;
		villain = v;
	}
	// Default constructor! 				Actor - Unknown, Age - 0, Villain - Unknown
	// String Actor constructor! 			Age - 0, Villain Unknown 
	// int Age constructor! 				Actor - Unknown, Villain Unknown
	// String Actor, int Age constructor! 	Villain Unknown
	// String Actor, int Age, String Villain constructor!		
	
	// ---------------------------------------
	public void getAge(){
		System.out.println(age);
	}
	public void getActor(){
		System.out.println(actor);
	}
	public void getVillain(){
		System.out.println(villain);
	}
	
	public void setAge(int a){
		this.age = a;
	}
	public void setActor(String a){
		this.actor = a;
	}
	public void setVillain(String v){
		this.villain = v;
	}
	// Create accessor and mutator methods for actor, age, and villain (6 total methods)
	// Ex: getAge and setAge
	


	// ---------------------------------------
	public void fight(){
		System.out.println("Spidey shoots his web at " + villain);
	}

	public void printArt(){				// Prints out Spidey!
	System.out.println("           :              ");  
    System.out.println("           ;              ");   
    System.out.println("          :               ");   
    System.out.println("          ;               ");   
    System.out.println("         /                ");   
    System.out.println("       o/                 ");   
    System.out.println("     ._/\\___,             ");    
    System.out.println("         \\                ");   
    System.out.println("         /    			  "); 
	}
}
