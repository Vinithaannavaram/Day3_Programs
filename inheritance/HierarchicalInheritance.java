package com.example.oops.inheritance;


abstract class product
{
	//sharing common state in Multiple and Hybrid Inheritance
	protected String Name;
	protected double Price;
	public product(String Name, double Price) {
		super();
		this.Name = Name;
		this.Price = Price;
	}
	
	public void showDetails()
	{
		
		System.out.println(Name + " : Rs. " + Price);
	}


}

class Electronics extends product
{

	public Electronics(String Name, double Price) {
		super(Name, Price);
		// TODO Auto-generated constructor stub
	}
	
	public void showWarranty()
	{
		System.out.println( Name + " This product comes with 2 years of warranty");
	}
	
	

}

class Grocery extends product
{

	public Grocery(String name, double Price) {
		super(name, Price);
		// TODO Auto-generated constructor stub
	}
	

	public void showExpiry()
	{
		System.out.println( Name + " This product will expire in 10 months");
	}
	
	

}



public class HierarchicalInheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Electronics e = new Electronics("Laptop" , 56000);
		Grocery g = new Grocery("Shampoo" , 500);
		
		e.showDetails();e.showWarranty();
		g.showDetails();g.showExpiry();
	}

}
