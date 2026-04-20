package app;

import java.io.IOException;
import java.util.Scanner;

public class StoreFront<StoreFrontServerThread>
{
	private InventoryManager inventoryManager;
	private ShoppingCart shoppingCart;
	private FileService fileService;

	public StoreFront()
	{
		inventoryManager = new InventoryManager();
		shoppingCart = new ShoppingCart();
		fileService = new FileService();
	}

	public static void main(String[] args)
	{
		StoreFront storeFront = new StoreFront();
		storeFront.start();
	}

	public void start()
	{
		try
		{
			inventoryManager.setInventory(fileService.readInventoryFromFile("inventory.txt"));
		}
		catch (IOException e)
		{
			System.out.println("Could not load inventory file. Starting with empty inventory.");
		}

		StoreFrontServer server = new StoreFrontServer(5555, inventoryManager, fileService);
		StoreFrontServerThread serverThread = new StoreFrontServerThread(server);
		serverThread.start();

		runStoreFrontMenu();
	}

	private void runStoreFrontMenu()
	{
		Scanner scanner = new Scanner(System.in);
		int choice = 0;

		while (choice != 3)
		{
			System.out.println("\n--- Store Front Menu ---");
			System.out.println("1. View Inventory");
			System.out.println("2. View Shopping Cart");
			System.out.println("3. Exit");
			System.out.print("Enter choice: ");

			choice = scanner.nextInt();

			switch (choice)
			{
				case 1:
					inventoryManager.displayInventory();
					break;
				case 2:
					shoppingCart.displayCart();
					break;
				case 3:
					System.out.println("Exiting Store Front...");
					break;
				default:
					System.out.println("Invalid choice.");
			}
		}

		scanner.close();
	}
}