import java.util.Random;

public class Bakery {

	private double money;
	private Inventory inventory;
	
	public Bakery()   {
		money = 50.00;
		inventory = new Inventory();
	}
	
	public double getMoney()   {
		return money;
	}
	
	public void displayMoney()   {
		System.out.println("Current balance: $" + money);
	}
	
	public boolean bakeItem(BakedGood item, int quantity)   {
		
		double totalCost = item.getCost() * quantity;
		
		if (money >= totalCost)   {
			money -= totalCost;
			
			for (int i = 0; i < quantity; i++)   {
				inventory.addItem(item);
			}
			
			System.out.println(quantity + " " + item.getName() + "(s) baked successfully!");
			System.out.println("Total cost: $" + totalCost);
			
			return true;
		}
		
		else   {
			System.out.println("Insufficient funds");
			System.out.println("You need $" + totalCost);
			System.out.println("Your balance is $" + money);
			
			return false;
		}
	}
	
	public void sellItem(int index)   {
	
		BakedGood item = inventory.getItem(index);
		
		inventory.removeItem(item);
		
		money += item.getPrice();
		
		System.out.println(item.getName() + " was sold for $" + item.getPrice() + "!");
	}
	
	public void displayInventory()   {
		inventory.displayInventory();
	}
	
	public int getItemCount()   {
		return inventory.getItemCount();
	}
	
	public void startDay()   {
		Random random = new Random();
		
		int cookiesSold = 0;
		int cupcakesSold = 0;
		int cakesSold = 0;
		
		double cookieEarnings = 0;
		double cupcakeEarnings = 0;
		double cakeEarnings = 0;
		
		double moneyEarned = 0;
		
		for (int i = inventory.getItemCount() - 1; i >= 0; i--) {

	        BakedGood item = inventory.getItem(i);

	        if (random.nextBoolean()) {

	            money += item.getPrice();
	            moneyEarned += item.getPrice(); 

	            if (item.getType().equals("Cookie")) {
	                cookiesSold++;
	                cookieEarnings += item.getPrice();
	            }
	            else if (item.getType().equals("Cupcake")) {
	                cupcakesSold++;
	                cupcakeEarnings += item.getPrice();
	            }
	            else if (item.getType().equals("Cake")) {
	                cakesSold++;
	                cakeEarnings += item.getPrice();
	            }

	            inventory.removeItem(item);
	        }
	    }

	    System.out.println("\n===== DAILY SALES REPORT =====");

	    System.out.println("Cookies sold: " + cookiesSold + " | Earned: $" + cookieEarnings);
	    System.out.println("Cupcakes sold: " + cupcakesSold + " | Earned: $" + cupcakeEarnings);
	    System.out.println("Cakes sold: " + cakesSold + " | Earned: $" + cakeEarnings);

	    System.out.println("------------------------------");
	    System.out.println("Total money earned: $" + moneyEarned);
	    System.out.println("Current balance: $" + money);
	}
}
