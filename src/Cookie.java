
public class Cookie extends BakedGood   {
	
	public Cookie(String name, double price, double cost)   {
		super(name, price, cost);
	}
	
	@Override
	public String getType()   {
		return "Cookie";
	}
}
