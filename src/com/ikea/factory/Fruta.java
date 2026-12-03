package com.ikea.factory;

public class Fruta extends Postre {
	public static final Double PRECIO_DEF = 3.0;
	
	public Fruta() {
		super(PRECIO_DEF);
	}

	@Override
	public void servir() {
		System.out.println("Sirviendo Fruta - Precio: " + precio);
	}

	@Override
	public String toString() {
		return "Fruta [precio=" + precio + "]";
	}
}