package app;

import java.util.ArrayList;
import java.util.Collections;

public class InventoryManager
{
	private ArrayList<SalableProduct> inventory;

	public InventoryManager()
	{
		inventory = new ArrayList<SalableProduct>();
	}

	public void addProduct(SalableProduct product)
	{
		inventory.add(product);
	}

	public void removeProduct(SalableProduct product)
	{
		inventory.remove(product);
	}

	public ArrayList<SalableProduct> getInventory()
	{
		return inventory;
	}

	public void setInventory(ArrayList<SalableProduct> products)
	{
		this.inventory = products;
	}

	public void updateInventory(ArrayList<SalableProduct> products)
	{
		this.inventory.clear();
		this.inventory.addAll(products);
	}

	public void sortInventoryAscending()
	{
		Collections.sort(inventory);
	}

	public void displayInventory()
	{
		if (inventory.isEmpty())
		{
			System.out.println("Inventory is empty.");
			return;
		}

		for (SalableProduct product : inventory)
		{
			System.out.println(product);
		}
	}
}