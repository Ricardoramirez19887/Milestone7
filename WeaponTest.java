package test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import app.Weapon;

public class WeaponTest
{
	@Test
	public void testWeaponConstructor()
	{
		Weapon weapon = new Weapon("Sword", "Sharp blade", 50.0f, 10, 0);

		assertEquals("Sword", weapon.getName());
		assertEquals("Sharp blade", weapon.getDescription());
		assertEquals(50.0f, weapon.getPrice(), 0.001);
		assertEquals(10, weapon.getQuantity());
	}
}