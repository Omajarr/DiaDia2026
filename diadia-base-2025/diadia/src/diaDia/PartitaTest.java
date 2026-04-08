package diaDia;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import diaDia.giocatore.Giocatore;

class PartitaTest {

	@Test
	void testPartitaNonVinta() {
		//arrange creo la partita
		Partita partita = new Partita();
		
		//act cioe' verifico quando il risultato
		assertFalse(partita.vinta());
	}
	
	@Test
	void TestPartitaVinta() {
		//1) arrange creo partita 
		Partita partita = new Partita();
		//2) act cioe' verifico quando il risultato
		partita.setStanzaCorrente(partita.getStanzaVincente());
		//3) assert
		assertTrue(partita.vinta());
	}
	
	@Test
	void TestCfu() {
		//1) arrange 
		Giocatore giocatore = new Giocatore();
		//2)act verifico la parita sul setcfu
		giocatore.setCfu(6);
		//3) assert
		assertEquals(6,giocatore.getCfu());
	}
}
