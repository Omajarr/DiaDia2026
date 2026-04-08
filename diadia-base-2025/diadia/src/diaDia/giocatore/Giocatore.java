package diaDia.giocatore;

import diaDia.attrezzi.Attrezzo;
import diaDia.attrezzi.Borsa;

public class Giocatore {
	
	private int cfu;
	
	private Borsa borsa;

    public Giocatore() {
        this.cfu = 20;           // CFU iniziali
        this.borsa = new Borsa(); // crea la borsa vuota
    }
	

	public int getCfu() {
		return this.cfu;
	}

	public void setCfu(int cfu) {
		this.cfu = cfu;		
	}
	
	 public Borsa getBorsa() {
	        return borsa;
	    }

	    // --- Azioni sul giocatore ---
	    public boolean prendiAttrezzo(Attrezzo attrezzo) {
	        return borsa.addAttrezzo(attrezzo);
	    }

	    public Attrezzo posaAttrezzo(String nomeAttrezzo) {
	        return borsa.removeAttrezzo(nomeAttrezzo);
	    }

}
