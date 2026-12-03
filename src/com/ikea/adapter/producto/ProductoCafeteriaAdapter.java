package com.ikea.adapter.producto;

import com.ikea.abstractfactory.Producto;
import com.ikea.abstractfactory.TypeColor;
import com.ikea.abstractfactory.TypeProducto;
import com.ikea.facade.producto.MontajeFacade;
import com.ikea.factory.ProductoCafeteria;

public class ProductoCafeteriaAdapter implements Producto {
	private final ProductoCafeteria productoCafeteria;
	
	public ProductoCafeteriaAdapter(ProductoCafeteria productoCafeteria) {
		this.productoCafeteria = productoCafeteria;
	}
	
	public ProductoCafeteria getProductoCafeteria() {
		return productoCafeteria;
	}

	// Métodos de Producto
	@Override
	public String getCategoria() {
		return "Cafetería";
	}
	
	@Override
	public TypeProducto getTipo() {
		return null;
	}

	@Override
	public Double getPrecio() {
		return this.productoCafeteria.getPrecio();
	}

	@Override
	public TypeColor getColor() {
		return null;
	}

	@Override
	public MontajeFacade getMontajeFacade() {
		return null;
	}

	@Override
	public String toString() {
		return productoCafeteria.toString();
	}
}
