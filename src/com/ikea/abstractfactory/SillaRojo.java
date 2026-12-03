package com.ikea.abstractfactory;

public class SillaRojo extends Silla{
	public SillaRojo(TypeSilla tipo, Double precio, Integer patas) {
		super(tipo, precio,TypeColor.ROJO, patas);
	}
}
