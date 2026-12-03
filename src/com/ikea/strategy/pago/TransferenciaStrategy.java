package com.ikea.strategy.pago;

import com.ikea.observer.Cliente;

public class TransferenciaStrategy implements PagoStrategy {
	private static final String IBAN_IKEA_DEF = "ES12 0049 0001 5012 3456 7890";
	private static final String BANCO_IKEA_DEF = "IKEA Banco ES";
	
	@Override
	public void pagar(Cliente cliente,Double total) {
		try {
	        if (total <= 0) {
	            throw new IllegalArgumentException("El importe debe ser mayor que cero.");
	        }
		
			System.out.println("Banco destino: " + BANCO_IKEA_DEF);
			System.out.println("IBAN: " + IBAN_IKEA_DEF);
			System.out.println("Titular cuenta destino: IKEA IBÉRICA SA.");
			System.out.println("Importe: " + String.format("%.2f", total) + " euros");
			System.out.println("Ordenante: " + cliente.getNombre() + cliente.getApellido());
			System.out.println("Transferencia registrada.");
		
		} catch (Exception e) {
	        System.err.println("Error al procesar el pago: " + e.getMessage());

		}
	}
}
