package org.TNSIF.cg.c2tc.oops;

public class ObjectDemo_Fooditem {
	
	//variable
		String name;
		double price;
		String category;
		
		void displayDetails()
		{
			System.out.println("Food Name: " +name);
			System.out.println("Price: "+price);
			System.out.println("Category: "+category);
			System.out.println("----------");
		}
		
		public static void main(String[] args) {
			ObjectDemo_Fooditem item1=new ObjectDemo_Fooditem ();
			item1.name="Beg Burger";
			item1.price=129.44;
			item1.category="Fast Food";
			
			ObjectDemo_Fooditem item2=new ObjectDemo_Fooditem ();
			item2.name="Panner Pizza";
			item2.price=229.44;
			item2.category="Itlian";
			
			ObjectDemo_Fooditem item3=new ObjectDemo_Fooditem ();
			item3.name="Cold Coffee";
			item3.price=129.44;
			item3.category="Beverage";
			
			item1.displayDetails();
			item2.displayDetails();
			item3.displayDetails();		
		}

	}

	
