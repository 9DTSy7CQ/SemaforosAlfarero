package es.etg.psp.dam; 
 
public class Main { 
    public static void main(String[] args) { 
 
        Exposicion exp = new Exposicion(); 
 
        Thread alfarero = new Thread(new Alfarero(exp)); 
        Thread vendedor  = new Thread(new Vendedor(exp)); 
 
        alfarero.start(); 
        vendedor.start(); 
    } 
} 