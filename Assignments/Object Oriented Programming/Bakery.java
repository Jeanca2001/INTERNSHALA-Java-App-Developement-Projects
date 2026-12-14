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
	// Asks until the customer types a whole number 
	public static int readChoice(Scanner input)
	{
		System.out.print("Enter item number (0 to finish): ");
		while (!input.hasNextInt())
		{
			System.out.println("Please type a number.");
			input.next(); // throw away what was typed
			System.out.print("Enter item number (0 to finish): ");
		}
		return input.nextInt();
	}
	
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
		
		Cake cake3 = new Cake();
		cake3.setName("Red Velvet");
		cake3.setPrice(45f);
		Cake cake4 = new Cake();
		cake4.setName("Carrot Cake");
		cake4.setPrice(35f);
		
		Pastry pastry3 = new Pastry();
		pastry3.setName("Butterscotch");
		pastry3.setPrice(11f);
		Pastry pastry4 = new Pastry();
		pastry4.setName("Pineapple");
		pastry4.setPrice(9f);
		
		Drink drink1 = new Drink(); // Drinks Menu: 2 Drinks 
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
		cakesList.add(cake3);
		cakesList.add(cake4);
		List<Pastry> pastriesList = new ArrayList<Pastry>();
		pastriesList.add(pastry1);
		pastriesList.add(pastry2);
		pastriesList.add(pastry3);
		pastriesList.add(pastry4);
	
		System.out.println("        JC's Special Menu         ");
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
		
		// Ordering system, combine cakes, pastries, and drinks in one list
		List<MenuItem> allItems = new ArrayList<MenuItem>();
		allItems.addAll(cakesList);
		allItems.addAll(pastriesList);
		allItems.addAll(drinksList);

		// Show the menu so the customer can choose 
		System.out.println();
		System.out.println("Place Your Order");
		System.out.println("------------------------------------");
		for (int i = 0; i < allItems.size(); i++)
		{
			System.out.println((i + 1) + ". " + allItems.get(i).getName());
		}

		Scanner input = new Scanner(System.in);
		List<MenuItem> order = new ArrayList<MenuItem>();

		int choice = readChoice(input);
		while (choice != 0)// stops when there is a 0 input
		{
			// Checks that the number is on the menu 
			if (choice >= 1 && choice <= allItems.size())
			{
				MenuItem item = allItems.get(choice - 1);
				order.add(item);
				System.out.println(item.getName() + " added.");
			}
			else
			{
				System.out.println("That number is not on the menu.");
			}
			
			choice = readChoice(input); // Gets next item, rejects non-numbers values
			}
			// Print the receipt for the customer 
			System.out.println();
			System.out.println("----------- RECEIPT -----------");
			float total = 0; // running total of the order

			// List each ordered item and add up the prices
			for (MenuItem item : order)
			{
			System.out.println(item.getName() + " : $" + item.getPrice());
			total += item.getPrice();
			}

			System.out.println("-------------------------------");
			System.out.println("Total: $" + total);
			System.out.println("Thank you for your order!");

			input.close();
		} // closes main
	  } // closes Bakery