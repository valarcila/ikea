package com.ikea.abstractfactory;

import com.ikea.facade.producto.SillaMontajeFacade;

public abstract class Silla extends Mobiliario{
	public Silla(TypeSilla tipo, Double precio, TypeColor color, Integer patas) {
		super("Silla", tipo, precio, color, null, patas);
		setMontajeFacade(new SillaMontajeFacade(this));
	}
}
