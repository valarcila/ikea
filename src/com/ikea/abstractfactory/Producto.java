package com.ikea.abstractfactory;

import com.ikea.facade.producto.MontajeFacade;

public interface Producto {
	public String getCategoria();
	public TypeProducto getTipo();
	public Double getPrecio();
	public TypeColor getColor();
	public MontajeFacade getMontajeFacade();
}
