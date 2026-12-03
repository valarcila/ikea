package com.ikea.abstractfactory;

import com.ikea.facade.producto.LamparaMontajeFacade;

public abstract class Lampara extends Decoracion {
	private Integer altura;
	
	public Lampara(TypeLampara tipo, Double precio, TypeColor color, TypeTamanio tamanio, Integer altura) {
		super("Lampara", tipo, precio, color, null, tamanio);
		setMontajeFacade(new LamparaMontajeFacade(this));
		this.altura = altura;
	}
	
	public Integer getAltura() {
		return altura;
	}
}
