package diaDia.ambienti;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import diaDia.attrezzi.Attrezzo;

class StanzaTest {

	@Test
	void testStanzAdiacente() {
		//arrewnge creo due stanze
		Stanza stanza1 = new Stanza("bibilo");
		Stanza stanza2 = new Stanza("mensa");
		
		//set modify
		stanza1.impostaStanzaAdiacente("nord", stanza2);
		//assert;
		assertEquals(stanza2,stanza1.getStanzaAdiacente("nord"));
		
	}
	
	@Test
	void testGetAtrezzo() {
		//arrange
		Stanza stanza = new Stanza("Mensa");
		Attrezzo osso = new Attrezzo("osso", 2);
		//modify
		stanza.addAttrezzo(osso);
		//assert
		assertEquals(osso, stanza.getAttrezzo("osso"));	
	}
	@Test
	void testAddAttrezzo() {
		//arrange
		Stanza stanza = new Stanza("Atrio");
		Attrezzo lanterna = new Attrezzo("lanterna",5);
		//assert
		assertTrue(stanza.addAttrezzo(lanterna));
		assertTrue(stanza.hasAttrezzo("lanterna"));
		
		
	}

}
