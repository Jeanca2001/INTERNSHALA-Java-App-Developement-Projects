import java.util.*;

abstract class MenuItem // Parent Class
{
	String name;
	float price;
	// GETTER
	public String getName()
	{	return name;	}
	public float getPrice()
	{	return price;	}

	// SETTER
	public void setName(String newName)
	{	this.name = newName;	}
	public void setPrice(float newPrice)
	{	this.price = newPrice;	}

	
		abstract void display(); 
	}


class Cake extends MenuItem // Child Class Changed was Pastry extends to Cake 
{
	@Override
	void display()
	{
		System.out.println(name + " : $" + price + " per pound");
	}
}

class Pastry extends MenuItem // Added to the code 
{
	@Override
	void display()
	{
		System.out.println(name + " : $" + price + " per piece");
	}
}

class Drink extends MenuItem // Class for drinks
{
	@Override
	void display()
	{
		System.out.println(name + " : $" + price + " per cup");
	}
}

public class Bakery // Bakery Class
{
	public static void main(String[] args)
	{
		/* `Cake` & `Pastry` Object creation */
		Cake cake1 = new Cake();
		Cake cake2 = new Cake();
		Pastry pastry1 = new Pastry();
		Pastry pastry2 = new Pastry();
	
		// Getter & Setter
		cake1.setName("Chocolate Brownie");
		cake1.setPrice(40f);
		cake2.setName("Chocolate Maple");
		cake2.setPrice(50f);
		pastry1.setName("Black Forest");
		pastry1.setPrice(10f);
		pastry2.setName("Choco Truffle");
		pastry2.setPrice(12f);
		
		Drink drink1 = new Drink(); // create two drink objects
		Drink drink2 = new Drink();
		drink1.setName("Coffee");
		drink1.setPrice(5f);
		drink2.setName("Hot Chocolate");
		drink2.setPrice(4f);

		List<Drink> drinksList = new ArrayList<Drink>();
		drinksList.add(drink1);
		drinksList.add(drink2);
	
		/* ArrayList for `Cakes` & `Pastries` */
		List<Cake> cakesList = new ArrayList<Cake>();
		cakesList.add(cake1);
		cakesList.add(cake2);
		List<Pastry> pastriesList = new ArrayList<Pastry>();
		pastriesList.add(pastry1);
		pastriesList.add(pastry2);
	
		System.out.println("        Today's Special Menu        ");
		System.out.println("------------------------------------");
		System.out.println();
		System.out.println("Special Cakes                       ");
		System.out.println("------------------------------------");
		/*cake1.display();
		cake2.display();*/
		for (Cake object : cakesList)
		{
			object.display();
		}
	
		System.out.println();
		System.out.println("Special Pastries                    ");
		System.out.println("------------------------------------");
		/*pastry1.display();
		pastry2.display();*/
	
		for (Pastry object : pastriesList)
		{
			object.display();
		}
		
		System.out.println();
		System.out.println("Drinks");
		System.out.println("------------------------------------");
		for (Drink object : drinksList)
		{
			object.display();
		}
	}
}