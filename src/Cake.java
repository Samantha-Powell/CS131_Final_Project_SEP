
public class Cake extends BakedGood   {
	
	public Cake (String name, double price, double cost)   {
		super(name, price, cost);
	}
	
	@Override
	public String getType()   {
		return "Cake";
	}
}