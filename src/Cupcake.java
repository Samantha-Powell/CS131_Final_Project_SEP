
public class Cupcake extends BakedGood   {
	
	public Cupcake (String name, double price, double cost)   {
		super(name, price, cost);
	}
	
	@Override
	public String getType()   {
		return "Cupcake";
	}
}
