package com.ikea.factory;

public class Agua extends Bebida {
	public static final Double PRECIO_DEF = 1.0;
	
	public Agua() {
		super(PRECIO_DEF);
	}

	@Override
	public void servir() {
		System.out.println("Sirviendo Agua - Precio: " + precio);
	}

	@Override
	public String toString() {
		return "Agua [precio=" + precio + "]";
	}
}
