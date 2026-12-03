package com.ikea.factory;

public class Cerveza extends Bebida {
	public static final Double PRECIO_DEF = 2.5;
	
	public Cerveza() {
		super(PRECIO_DEF);
	}

	@Override
	public void servir() {
		System.out.println("Sirviendo Cerveza - Precio: " + precio);
	}

	@Override
	public String toString() {
		return "Cerveza [precio=" + precio + "]";
	}
}

