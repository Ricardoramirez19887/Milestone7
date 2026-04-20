package app;

import java.util.ArrayList;

public class ShoppingCart
{
	private ArrayList<SalableProduct> cart;

	public ShoppingCart()
	{
		cart = new ArrayList<SalableProduct>();
	}

	public void addProduct(SalableProduct product)
	{
		cart.add(product);
	}

	public void removeProduct(SalableProduct product)
	{
		cart.remove(product);
	}

	public void displayCart()
	{
		if (cart.isEmpty())
		{
			System.out.println("Shopping cart is empty.");
			return;
		}

		for (SalableProduct product : cart)
		{
			System.out.println(product);
		}
	}
}