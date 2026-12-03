package com.ikea.abstractfactory;

import com.ikea.facade.producto.MesaMontajeFacade;

public abstract class Mesa extends Mobiliario {
	public Mesa(TypeMesa tipo, Double precio, TypeColor color, Integer patas) {
		super("Mesa", tipo, precio, color, null, patas);
		setMontajeFacade(new MesaMontajeFacade(this));
	}
}
