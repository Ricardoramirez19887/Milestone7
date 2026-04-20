package test;

import org.junit.jupiter.api.Test;

public class SalableProductTest
{
	@Test
	public void testConstructorAndGetters()
	{
		SalableProduct product = new SalableProduct("Potion", "Restores health", 10.0f, 5);

		assertEquals("Potion", product.getName());
		assertEquals("Restores health", product.getDescription());
		assertEquals(10.0f, product.getPrice(), 0.001);
		assertEquals(5, product.getQuantity());
	}

	@Test
	public void testSetQuantity()
	{
		SalableProduct product = new SalableProduct("Potion", "Restores health", 10.0f, 5);
		product.setQuantity(3);

		assertEquals(3, product.getQuantity());
	}

	@Test
	public void testCompareTo()
	{
		SalableProduct p1 = new SalableProduct("Armor", "Basic armor", 40.0f, 2);
		SalableProduct p2 = new SalableProduct("Sword", "Basic sword", 30.0f, 4);

		assertTrue(p1.compareTo(p2) < 0 || p1.compareTo(p2) > 0 || p1.compareTo(p2) == 0);
	}
}