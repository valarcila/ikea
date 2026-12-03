package com.ikea.state;

public interface CompraStateTransicion extends CompraState{
	public void empezarCompra();
	public void cogerCompra();
	public void rechazarPago();
	public void finalizarCompra();
	public void perder();
	public void visitarCafeteria();
}
