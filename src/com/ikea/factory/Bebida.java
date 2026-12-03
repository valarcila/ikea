package com.ikea.factory;

public abstract class Bebida extends ProductoCafeteria{
	public Bebida(Double precio) {
		super(precio);
	}

	public abstract void servir();
}
