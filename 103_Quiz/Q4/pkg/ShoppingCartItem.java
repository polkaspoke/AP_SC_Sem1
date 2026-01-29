package pkg;
import java.util.*;

public class ShoppingCartItem {
    private String itemName;
	private double itemCost;
	private int quantity;
	
	public ShoppingCartItem(){
	    this.itemName = ("Nothing");
	    this.itemCost = 0.0;
	    this.quantity = 0;
	}
	public ShoppingCartItem(String n, double c, int q){
	    this.itemName = n;
	    this.itemCost = c;
	    this.quantity = q;
	}
	
	//Cart to string:
	public void cartToString(){
	    System.out.println("You have " + quantity + " of " + itemName + " for " + itemCost + " each.");
	}
	
	//Get things
	public String getItemName(){
	    return itemName;
	}
	public int getQuantity(){
	    return quantity;
	}
	public double getItemCost(){
	    return itemCost;
	}
	
	//Get cost
	public double getTotalCost(){
	    return (itemCost * quantity);
	}
	public double getTotalWithTax(){
	    return ((itemCost * quantity) * 1.12);
	}
	
	//Calc
	public double quantityToCostCalculator(int qu){
	    return (itemCost * qu);
	}
	
	//comp
	public boolean compareItemCost(ShoppingCartItem it2){
	    if(it2.getItemCost() > itemCost){
	        return true;
	    }
	    else{
	        return false;
	    }
	}
	
	//copy
	public ShoppingCartItem copyCart(){
	    return this;
	}

}
