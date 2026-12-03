package com.ikea.abstractfactory;

public enum TypeSilla implements TypeProducto{
	PRISMA_RECTANGULAR("prisma rectangular"), CILINDRICA("cilíndrica"), PIRAMIDAL("piramidal");
	
	private String silla;

	TypeSilla(String silla) {
		this.silla=silla;
	}

	@Override
	public String descripcionTipo() {
		return silla;
	}
}
