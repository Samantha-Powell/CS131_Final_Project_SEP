import java.util.Scanner;

public class BakeryGame {
	private static Scanner input = new Scanner(System.in);
	private static Bakery bakery = new Bakery();
	private static int day = 1;
	private static boolean dayStarted = false;
	private static double moneyGoal;

	public static void main(String[] args)   {
		clear();
		
		System.out.println("===== WELCOME TO BAKERY SIMULATOR =====");
		System.out.println("Your starting balance is $50.00");
		System.out.println("Enter your money goal: $");
		
		moneyGoal = input.nextDouble();
		
		int choice;
		
		do   {
			displayMenu();
			choice = input.nextInt();
			
			switch (choice)   {
				case 1:
					clear();
					if (!dayStarted)   {
						bakeProduct();
					}
					
					else   {
						System.out.println("You can't bake after the day has started");
					}
					break;
				
				case 2:
					clear();
					bakery.displayMoney();
					break;
					
				case 3:
					clear();
					bakery.displayInventory();
					break;
					
				case 4:
					clear();
				    if (!dayStarted) {

				        dayStarted = true;

				        bakery.startDay();

				        System.out.println("\nDay " + day + " is over!");

				        if (bakery.getMoney() >= moneyGoal) {

				            System.out.println("\nCONGRATULATIONS!");
				            System.out.println("You reached your money goal!");
				            System.out.println("Final balance: $" + bakery.getMoney());

				            choice = 5;
				            }
				        
				        else {
				        	day++;
				            dayStarted = false;
				        }
				    } 
				    
				    else {
				        System.out.println("You have already completed this day");
				    }
				    break;
					
				case 5:
					System.out.println("Thank you for playing Bakery Simulator!");
					break;
					
				default:
					System.out.println("Invalid choice, try again");
			}
			
			if (choice != 5)   {
				System.out.println("\nPress Enter to continue...");
				input.nextLine();
				input.nextLine(); 
			}
		}
		
		while (choice != 5);
	}
	
	public static void clear() {
	    System.out.print("\033[H\033[2J\033[3J");
	    System.out.flush();
	}
	
	public static void displayMenu()   {
		clear();
		
		System.out.println("\n===== Bakery Simulator =====");
		System.out.println("Day " + day);
		System.out.println("----------------------------");
		
		System.out.println("1. Bake Products");
		System.out.println("2. Check Money");
		System.out.println("3. View Inventory");
		System.out.println("4. Start Day");
		System.out.println("5. Exit Game");
		System.out.println("----------------------------");
		
		System.out.println("What would you like to do?");
		
	}
	
	public static void bakeProduct()   {
		
		System.out.println("\nWhat would you like to bake?");
		System.out.println("1. Cookie - $1.00");
		System.out.println("2. Cupcake - $1.50");
		System.out.println("3. Cake - $5.00");
		System.out.println("Enter your choice: ");
		
		int choice = input.nextInt();
		
		System.out.println("How many would you like to bake?");
		int quantity = input.nextInt();
		
		if (quantity <= 0)   {
			System.out.println("Please enter a valid quantity");
			return;
		}
		
		switch (choice)   {
		
		case 1:
			bakery.bakeItem(new Cookie("Chocolate Chip Cookie", 3.00, 1.00), quantity);
			break;
			
		case 2:
			bakery.bakeItem(new Cupcake("Vanilla cupcake", 4.00, 1.50), quantity);
			break;
			
		case 3:
			bakery.bakeItem(new Cake("Chocolate cake", 12.00, 5.00), quantity);
			break;
			
		default:
			System.out.println("Invalid choice");
		}
	}
	
public static void sellProduct()   {
	
	bakery.displayInventory();
	
	if (bakery.getItemCount() == 0)   {
		return;
	}
	
	System.out.println("Which item would you like to sell?");
	System.out.println("1. Cookie");
	System.out.println("2. Cupcake");
	System.out.println("3. Cake");
	System.out.println("Enter item number: ");
	
	int choice = input.nextInt();
	
	if (choice >= 1 && choice <= bakery.getItemCount())   {
		bakery.sellItem(choice - 1);
	}
	
	else   {
		System.out.println("Invalid item number");
		}
	}
}

