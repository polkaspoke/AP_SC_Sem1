package pkg;
import java.util.Scanner;
import java.util.Random;


public class Dog {
	String name;
	int age;
	String breed;
	
	//C0nstructors:
	
	public Dog() {
		name = ("Cliford");
		age = 3;
		breed = ("big red dog");
		
	}
	public Dog(String n) {
		name = n;
		age = 1;
		breed = ("dog dog");
		
	}
	public Dog(String n, String b) {
		name = n;
		age = 1;
		breed = b;
		
	}
	public Dog(String n, int a) {
		name = n;
		age = a;
		breed = ("dog dog");
		
	}
	public Dog(String n, int a, String b) {
		name = n;
		age = a;
		breed = b;
		
	}
	
	//METHODS:
	
		//SET:
	public void setName(String name){
		this.name = name;
	}
	public void setAge(int age){
		this.age = age;
	}
	public void setBreed(String breed){
		this.breed = breed;
	}
	
		//GET:
	public String getName(){
		return name;
	}
	public void getAge(){
		System.out.println(age);
	}
	public void getBreed(){
		System.out.println(breed);
	}
	
		//METHODS(Goofy):
	public boolean isSleeping(){
		int may = (int)(Math.random()*2);
		
		if(may == 0){
			return true;
		}
		else if (may == 1){
			return false;
		}
		else{
			return false;
		}
	}
	public void bark(){
		System.out.println(name + " barks!");
	}
	
	

}
