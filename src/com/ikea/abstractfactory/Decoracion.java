package com.ikea.abstractfactory;

import com.ikea.facade.producto.MontajeFacade;

public abstract class Decoracion extends ProductoBase{
	protected TypeTamanio tamanio;

	public Decoracion(String categoria, TypeProducto tipo, Double precio, TypeColor color,MontajeFacade montajeFacade,TypeTamanio tamanio) {
		super(categoria, tipo, precio, color,montajeFacade);
		this.tamanio=tamanio;
	}

	public TypeTamanio getTam() {
		return this.tamanio;
	}
	
	@Override
	public String toString() {
		return super.toString()+ ", tamaño: " + this.tamanio.getTamanio();
	}
}
