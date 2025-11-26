package es.etg.psp.dam;

public class Alfarero implements Runnable {

    private static final String NUMERO_PLATO = "Plato nº ";
    private static final int NUMERO_TOTAL = 10;
    private static final int TIEMPO_ESPERA = 2000;

    private Exposicion exposicion;

    public Alfarero(Exposicion exp) {
        this.exposicion = exp;
    }

    @Override
    public void run() {
        for (int i = 1; i <= NUMERO_TOTAL; i++) {

            exposicion.exponer(NUMERO_PLATO + i);

            try {
                Thread.sleep(TIEMPO_ESPERA);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
