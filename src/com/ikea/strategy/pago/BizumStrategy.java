package com.ikea.strategy.pago;

import com.ikea.observer.Cliente;

public class BizumStrategy implements PagoStrategy {
	@Override
	public void pagar(Cliente cliente,Double total) {
		try {
	        if (total <= 0) {
	            throw new IllegalArgumentException("El importe debe ser mayor que cero.");
	        }
			
			System.out.println("Enviando solicitud de Bizum a " + cliente.getNombre() + " " + cliente.getApellido() + " con teléfono " +cliente.getTelefono() + ".");
			System.out.println("Importe: " + String.format("%.2f", total) + " euros");
			System.out.println("Esperando confirmación en app bancaria...");
			System.out.println("Pago aceptado.");
			
		} catch (Exception e) {
	        System.err.println("Error al procesar el pago: " + e.getMessage());
		}
	}
}
