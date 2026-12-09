
public class BakedGood {
	
	private String name;
	private double price;
	private double cost;

	public BakedGood(String name, double price, double cost)   {
		this.name = name;
		this.price = price;
		this.cost = cost;
	}
	
	public String getName()   {
		return name;
	}
	
	public double getPrice()   {
		return price;
	}
	
	public double getCost()   {
		return cost;
	}
	
	public String getType()   {
		return "Baked Good";
	}
	
	public double calculateProfit()   {
		return price - cost;
	}
	
	public void displayInfo()   {
		System.out.println("Name: " + name);
		System.out.println("Price: $" + price);
		System.out.println("Cost to make: $" + cost);
		System.out.println("Profit: $" + calculateProfit());
	}
}
