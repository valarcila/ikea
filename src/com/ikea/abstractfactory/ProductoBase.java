package com.ikea.abstractfactory;

import com.ikea.facade.producto.MontajeFacade;

public abstract class ProductoBase implements Producto {
	protected String categoria;
	protected TypeProducto tipo;
	protected Double precio;
	protected TypeColor color;
	protected MontajeFacade montajeFacade;
	
	public ProductoBase(String categoria, TypeProducto tipo, Double precio, TypeColor color, MontajeFacade montajeFacade) {
		super();
		this.categoria=categoria;
		this.tipo = tipo;
		this.precio = precio;
		this.color = color;
		this.montajeFacade = montajeFacade;
	}
	
	public String getCategoria() {
		return categoria;
	}

	public TypeProducto getTipo() {
		return tipo;
	}

	public Double getPrecio() {
		return precio;
	}

	public TypeColor getColor() {
		return color;
	}

	@Override
	public MontajeFacade getMontajeFacade() {
		return montajeFacade;
	}

	public void setMontajeFacade(MontajeFacade montajeFacade) {
		this.montajeFacade = montajeFacade;
	}

	@Override
	public String toString() {
		return this.categoria + " - tipo: " + tipo.descripcionTipo() + ", color: " + color + ", precio: " + String.format("%.2f", precio) + " euros";
	}
}
