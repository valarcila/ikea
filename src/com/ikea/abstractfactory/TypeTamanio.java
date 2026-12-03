package com.ikea.abstractfactory;

public enum TypeTamanio {
	GRANDE("grande"), ESTANDAR("estándar"), PEQUEÑO("pequeño");

	private String tamanio;
	
	TypeTamanio(String tamanio) {
		this.tamanio=tamanio;
	}

	public String getTamanio() {
		return tamanio;
	}
}
