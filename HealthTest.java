package test;

import org.junit.jupiter.api.Test;

import app.Health;

public class HealthTest
{
	@Test
	public void testHealthConstructor()
	{
		Health health = new Health("Potion", "Heals player", 12.0f, 8);

		assertEquals("Potion", health.getName());
		assertEquals("Heals player", health.getDescription());
		assertEquals(12.0f, health.getPrice(), 0.001);
		assertEquals(8, health.getQuantity());
	}
}