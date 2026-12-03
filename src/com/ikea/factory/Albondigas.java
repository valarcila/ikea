package com.ikea.factory;

public class Albondigas extends Principal {
	public static final Double PRECIO_DEF = 8.5;
	
	public Albondigas() {
		super(PRECIO_DEF);
	}

	@Override
	public void servir() {
		System.out.println("Sirviendo Albondigas - Precio: " + precio);
	}

	@Override
	public String toString() {
		return "Albondigas [precio=" + precio + "]";
	}
}
