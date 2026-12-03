package com.ikea.factory;

public abstract class Principal extends ProductoCafeteria{
	public Principal(Double precio) {
		super(precio);
	}

	public abstract void servir();
}
