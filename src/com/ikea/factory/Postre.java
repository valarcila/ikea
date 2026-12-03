package com.ikea.factory;

public abstract class Postre extends ProductoCafeteria{
	public Postre(Double precio) {
		super(precio);
	}

	public abstract void servir();
}
