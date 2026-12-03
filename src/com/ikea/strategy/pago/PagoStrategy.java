package com.ikea.strategy.pago;
import com.ikea.observer.Cliente;

public interface PagoStrategy {
	void pagar(Cliente cliente,Double total);
}
