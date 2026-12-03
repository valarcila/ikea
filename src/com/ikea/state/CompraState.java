package com.ikea.state;

import com.ikea.context.Menu;

public interface CompraState {
	public void procesar();
	public Boolean sePuedePagar();
	public Boolean sePuedeAgregarAlCarrito();
	public String getNombreSencillo();
	public void mostrarMenu();
	public void procesarOpcion(Integer opcion, Menu menu);
}
