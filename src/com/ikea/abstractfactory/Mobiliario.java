package com.ikea.abstractfactory;

import com.ikea.facade.producto.MontajeFacade;

public abstract class Mobiliario extends ProductoBase{
	protected Integer patas;

	public Mobiliario(String categoria, TypeProducto tipo, Double precio, TypeColor color,MontajeFacade montajeFacade,Integer patas) {
		super(categoria, tipo, precio, color,montajeFacade);
		this.patas=patas;
	}

	public Integer getPatas() {
		return this.patas;
	}
	
	@Override
	public String toString() {
		return super.toString() + ", " + this.patas + " patas";
	}
}
