package com.ikea.abstractfactory;

public class PelucheMonoRojo extends PelucheMono {
	public PelucheMonoRojo(TypePelucheMono tipo, Double precio, TypeTamanio tamanio, Boolean complementos) {
		super(tipo, precio, TypeColor.ROJO, tamanio, complementos);
	}
}