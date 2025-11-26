package es.etg.psp.dam;

import java.util.concurrent.Semaphore;

public class Exposicion {

    private static final String ALFARERO_EXPONE = "Alfarero expone su  ";
    private static final String VENDEDOR_VENDE = "Vendedor vende el ";
     private static final int SEMAFORO_LLENO  = 1;

    private String obra = null;

    private Semaphore semVacio = new Semaphore(SEMAFORO_LLENO, true);

    private Semaphore semLleno = new Semaphore(0, true);

    public void exponer(String nuevaObra) {
        try {
            semVacio.acquire();

            obra = nuevaObra;
            System.out.println(ALFARERO_EXPONE + obra);

            semLleno.release();

        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public String vender(String textoPedido) {
        String vendida = null;
        try {
            semLleno.acquire();

            vendida = textoPedido;
            System.out.println(VENDEDOR_VENDE + vendida);

            obra = null;

            semVacio.release();

        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return vendida;
    }
}