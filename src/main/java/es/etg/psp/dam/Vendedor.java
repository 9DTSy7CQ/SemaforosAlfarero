package es.etg.psp.dam; 
 
public class Vendedor implements Runnable { 
 
    private static final String NUMERO_PLATO = "Plato nº "; 
    private static final int NUMERO_TOTAL = 10; 
 
    private Exposicion exposicion; 
 
    public Vendedor(Exposicion exp) { 
        this.exposicion = exp; 
    } 
 
    @Override 
    public void run() { 
        for (int i = 1; i <= NUMERO_TOTAL; i++) { 
            exposicion.vender(NUMERO_PLATO + i); 
        } 
    } 
} 