package com.ikea.factory;

public abstract class ProductoCafeteria {
	protected Double precio;
	
	public ProductoCafeteria(Double precio) {
		this.precio=precio;
	}
	
	public abstract void servir();
	
	public final Double getPrecio() {
		return precio;
	}

	public final void setPrecio(Double precio) {
		this.precio = precio;
	}
}
