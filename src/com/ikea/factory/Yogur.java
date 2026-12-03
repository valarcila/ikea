package com.ikea.factory;

public class Yogur extends Postre {
	public static final Double PRECIO_DEF = 3.5;
	
	public Yogur() {
		super(PRECIO_DEF);
	}

	@Override
	public void servir() {
		System.out.println("Sirviendo Yogur - Precio: " + precio);
	}

	@Override
	public String toString() {
		return "Yogur [precio=" + precio + "]";
	}
}
