package POP.Projekt;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RennpositionTest {

	@Test
	void testIstSchnellerAls() {
		Rennposition r1 = new Rennposition(1, "Max Verstappen", "Red Bull Racing", 80000); // 1:20.000
		Rennposition r2 = new Rennposition(2, "Lewis Hamilton", "Mercedes-AMG", 85000); // 1:25.000

		assertTrue(r1.istSchnellerAls(r2), "r1 sollte schneller als r2 sein");
		assertFalse(r2.istSchnellerAls(r1), "r2 sollte nicht schneller als r1 sein");
	}

	@Test
	void testGetters() {
		Rennposition r = new Rennposition(3, "Michael Schumacher", "Ferrari", 90000);
		assertEquals(3, r.getPosition());
		assertEquals("Michael Schumacher", r.getName());
		assertEquals("Ferrari", r.getTeam());
		assertEquals(90000, r.getRundenzeitMillis());
	}
}
