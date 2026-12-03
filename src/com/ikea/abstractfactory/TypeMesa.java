package com.ikea.abstractfactory;

public enum TypeMesa implements TypeProducto {
	CUADRADA("cuadrada"), RECTANGULAR("rectangular"), OVALADA("ovalada"), HEXAGONAL("hexagonal"), CIRCULAR("circular");

	private String mesa;
	
	TypeMesa(String mesa) {
		this.mesa=mesa;
	}

	@Override
	public String descripcionTipo() {
		return mesa;
	}
}
