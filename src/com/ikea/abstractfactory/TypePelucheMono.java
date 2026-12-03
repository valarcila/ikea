package com.ikea.abstractfactory;

public enum TypePelucheMono implements TypeProducto{
	DE_ALGODON("algodón"), DE_POLIESTER("poliéster"), RELLENO_DE_FIBRA_HUECA_SILICONADA("fibra siliconada");

	private String pelucheMono;
	TypePelucheMono(String pelucheMono) {
		this.pelucheMono=pelucheMono;
	}

	@Override
	public String descripcionTipo() {
		return pelucheMono;
	}
}
