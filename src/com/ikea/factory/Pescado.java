package com.ikea.factory;

public class Pescado extends Principal {
	public static final Double PRECIO_DEF = 9.0;
	
	public Pescado() {
		super(PRECIO_DEF);
	}

	@Override
	public void servir() {
		System.out.println("Sirviendo Pescado - Precio: " + precio);
	}

	@Override
	public String toString() {
		return "Pescado [precio=" + precio + "]";
	}
}