package com.ikea.strategy.pago;


import com.ikea.observer.Cliente;

public class TarjetaStrategy implements PagoStrategy {
	public static final String NUMERO_TARJ_DEF = "1234 5678 9012 3456";
	
	private String numeroTarjeta;
	
	public TarjetaStrategy() {
		this(NUMERO_TARJ_DEF);
	}
	
	public TarjetaStrategy(String numeroTarjeta) {
		this.numeroTarjeta = numeroTarjeta;
	}
	
	@Override
	public void pagar(Cliente cliente,Double total) {
	    try {
	        if (total <= 0) {
	            throw new IllegalArgumentException("El importe debe ser mayor que cero.");
	        }

	        String cuatroDigitos = numeroTarjeta.substring(numeroTarjeta.length() - 4);
	        
	        System.out.println("Procesando pago con tarjeta **** **** **** " + cuatroDigitos);
	        System.out.println("Importe: " + String.format("%.2f", total) + " euros");

	    } catch (Exception e) {
	        System.err.println("Error al procesar el pago: " + e.getMessage());
	    }
	}
}
