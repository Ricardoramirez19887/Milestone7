package test;

import static org.junit.Assert.*;
import java.util.ArrayList;
import org.junit.Test;
import app.InventoryManager;
import app.SalableProduct;

public class InventoryManagerTest
{
	@Test
	public void testInventoryInitialization()
	{
		InventoryManager manager = new InventoryManager();
		assertNotNull(manager.getProducts());
	}

	@Test
	public void testAddProduct()
	{
		InventoryManager manager = new InventoryManager();
		SalableProduct product = new SalableProduct("Potion", "Restores health", 10.0f, 5);

		manager.addProduct(product);

		assertTrue(manager.getProducts().contains(product));
	}

	@Test
	public void testRemoveProduct()
	{
		InventoryManager manager = new InventoryManager();
		SalableProduct product = new SalableProduct("Potion", "Restores health", 10.0f, 5);

		manager.addProduct(product);
		manager.removeProduct(product);

		assertFalse(manager.getProducts().contains(product));
	}

	@Test
	public void testReturnInventory()
	{
		InventoryManager manager = new InventoryManager();
		ArrayList<SalableProduct> inventory = manager.getProducts();

		assertNotNull(inventory);
	}
}
