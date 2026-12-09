import java.util.ArrayList;

public class Inventory {
	private ArrayList<BakedGood> bakedGoods;
	
	public Inventory()   {
		bakedGoods = new ArrayList<BakedGood>();
	}
	
	public void addItem(BakedGood item)   {
		bakedGoods.add(item);
	}
	
	public void removeItem(BakedGood item)   {
		bakedGoods.remove(item);
	}
	
	public void displayInventory() {

	    int cookies = 0;
	    int cupcakes = 0;
	    int cakes = 0;

	    for (int i = 0; i < bakedGoods.size(); i++) {

	        BakedGood item = bakedGoods.get(i);

	        if (item.getType().equals("Cookie")) {
	            cookies++;
	        } else if (item.getType().equals("Cupcake")) {
	            cupcakes++;
	        } else if (item.getType().equals("Cake")) {
	            cakes++;
	        }
	    }

	    System.out.println("\n===== BAKERY INVENTORY =====");

	    System.out.println(cookies + " Cookies");
	    System.out.println(cupcakes + " Cupcakes");
	    System.out.println(cakes + " Cakes");
		}
	
	public int getItemCount()   {
		return bakedGoods.size();
	}
	
	public BakedGood getItem(int index)   {
		return bakedGoods.get(index);
	}
	
	public boolean containsItem(BakedGood item)   {
		return bakedGoods.contains(item);
	}

}
