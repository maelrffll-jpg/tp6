package ticketmachine;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

class TicketMachineTest {
	private static final int PRICE = 50; // Une constante

	private TicketMachine machine; // l'objet à tester

	@BeforeEach
	public void setUp() {
		machine = new TicketMachine(PRICE); // On initialise l'objet à tester
	}

	@Test // S1 : le prix affiché correspond à l'initialisation
	void priceIsCorrectlyInitialized() {
		assertEquals(PRICE, machine.getPrice(), "Initialisation incorrecte du prix");
	}

	@Test // S2 : la balance change quand on insère de l'argent
	void insertMoneyChangesBalance() {
		machine.insertMoney(10);
		machine.insertMoney(20);
		assertEquals(10 + 20, machine.getBalance(), "La balance n'est pas correctement mise à jour");
	}

	@Test // S3 : pas d'impression si le montant est insuffisant
	void doesNotPrintIfInsufficientAmount() {
		machine.insertMoney(PRICE - 1);
		assertFalse(machine.printTicket(), "Un ticket ne doit pas être imprimé sans assez d'argent");
	}

	@Test // S4 : impression si le montant est suffisant
	void printsIfSufficientAmount() {
		machine.insertMoney(PRICE);
		assertTrue(machine.printTicket(), "Le ticket doit être imprimé avec assez d'argent");
	}

	@Test // S5 : la balance est décrémentée du prix du ticket
	void balanceDecreasedAfterPrint() {
		machine.insertMoney(PRICE + 20);
		machine.printTicket();
		assertEquals(20, machine.getBalance(), "La balance doit être décrémentée du prix");
	}

	@Test // S6 : le total est mis à jour à l'impression, pas avant
	void totalUpdatedOnlyWhenTicketPrinted() {
		machine.insertMoney(PRICE);
		assertEquals(0, machine.getTotal(), "Le total ne doit pas changer à l'insertion");
		machine.printTicket();
		assertEquals(PRICE, machine.getTotal(), "Le total doit être mis à jour à l'impression");
	}

	@Test // S7 : refund() rend la monnaie
	void refundReturnsCorrectAmount() {
		machine.insertMoney(30);
		assertEquals(30, machine.refund(), "refund() doit rendre la balance");
	}

	@Test // S8 : refund() remet la balance à zéro
	void refundResetsBalance() {
		machine.insertMoney(30);
		machine.refund();
		assertEquals(0, machine.getBalance(), "refund() doit remettre la balance à zéro");
	}

	@Test // S9 : on ne peut pas insérer un montant négatif
	void cannotInsertNegativeAmount() {
		assertThrows(IllegalArgumentException.class, () -> machine.insertMoney(-5));
	}

	@Test // S10 : on ne peut pas créer une machine à prix négatif
	void cannotCreateMachineWithNegativePrice() {
		assertThrows(IllegalArgumentException.class, () -> new TicketMachine(-1));
	}
}